import Vue from 'vue'
import { Loading, Message } from 'element-ui'
import i18n from '@/i18n'
import selectLoginUser from '@/components/user/selectLoginUser.vue'
import { externalCodeLogin, _loadStaffPrivileges } from '@/api/user/loginApi'
import { _loadCommunityInfo } from '@/api/community/communityApi'

let processing = false

/**
 * 从路由或浏览器 search 中解析外部单点登录 code。
 * hash 模式下 ?code= 在 # 之前时 to.query 读不到；外部系统也可能把整段回调 URL 当作 code。
 */
export function extractExternalLoginCode(to) {
  let rawCode = to && to.query && to.query.code

  if (!rawCode && typeof window !== 'undefined' && window.location.search) {
    const params = new URLSearchParams(window.location.search)
    rawCode = params.get('code')
  }

  if (!rawCode) {
    return null
  }

  let code = String(rawCode).trim()

  try {
    code = decodeURIComponent(code)
  } catch (e) {
    // 已解码或非标准编码，保持原值
  }

  if (/^https?:\/\//i.test(code) || /[?&]code=/i.test(code)) {
    try {
      const url = /^https?:\/\//i.test(code)
        ? new URL(code)
        : new URL('http://local?' + code.replace(/^\?/, ''))
      const nested = url.searchParams.get('code')
      if (nested) {
        return nested
      }
    } catch (e) {
      // URL 解析失败时走正则兜底
    }

    const match = code.match(/[?&]code=([^&#]+)/i)
    if (match) {
      try {
        return decodeURIComponent(match[1])
      } catch (e) {
        return match[1]
      }
    }
  }

  return code
}

/** 清除地址栏中的 code 参数（含 # 前的 search） */
export function cleanExternalLoginCodeFromUrl(to) {
  if (typeof window === 'undefined') {
    return
  }

  const query = { ...(to.query || {}) }
  delete query.code

  if (window.location.search) {
    const params = new URLSearchParams(window.location.search)
    if (params.has('code')) {
      params.delete('code')
      const search = params.toString()
      const newUrl = window.location.pathname +
        (search ? '?' + search : '') +
        (window.location.hash || '')
      window.history.replaceState(null, '', newUrl)
    }
  }

  return {
    path: to.path,
    query,
    replace: true
  }
}

export async function completeLogin(userData) {
  localStorage.setItem('token', userData.token)
  localStorage.setItem('user', JSON.stringify({
    userId: userData.userId,
    name: userData.name,
    tel: userData.tel
  }))
  await _loadStaffPrivileges()
  await _loadCommunityInfo()
}

function openUserSelectDialog(users) {
  return new Promise((resolve, reject) => {
    const Constructor = Vue.extend(selectLoginUser)
    const instance = new Constructor({ i18n })
    const el = document.createElement('div')
    document.body.appendChild(el)
    instance.$mount(el)

    let resolved = false
    const cleanup = () => {
      instance.$destroy()
      if (instance.$el && instance.$el.parentNode) {
        instance.$el.parentNode.removeChild(instance.$el)
      }
    }

    instance.$on('select', (user) => {
      resolved = true
      cleanup()
      resolve(user)
    })

    instance.$watch(() => instance.dialogVisible, (visible) => {
      if (!visible && !resolved) {
        cleanup()
        reject(new Error('cancelled'))
      }
    })

    instance.openDialog(users)
  })
}

function normalizeLoginUsers(data) {
  if (!data) {
    return []
  }
  return Array.isArray(data) ? data : [data]
}

export async function processExternalCodeLogin(code) {
  if (processing) {
    return { success: false, skipped: true }
  }

  processing = true
  let loadingInstance = null

  try {
    loadingInstance = Loading.service({
      lock: true,
      text: '单点登录中...',
      spinner: 'el-icon-loading',
      background: 'rgba(0, 0, 0, 0.7)'
    })

    localStorage.clear()

    const res = await externalCodeLogin(code)
    const users = normalizeLoginUsers(res.data)

    if (users.length === 0) {
      return { success: false }
    }

    if (users.length > 1) {
      loadingInstance.close()
      loadingInstance = null
      const user = await openUserSelectDialog(users)
      await completeLogin(user)
      return { success: true }
    }

    await completeLogin(users[0])
    return { success: true }
  } catch (error) {
    if (error && error.message === 'cancelled') {
      return { success: false }
    }
    const msg = typeof error === 'string' ? error : (error.msg || '单点登录失败，请重试')
    Message.error(msg)
    return { success: false, error: msg }
  } finally {
    if (loadingInstance) {
      loadingInstance.close()
    }
    processing = false
  }
}
