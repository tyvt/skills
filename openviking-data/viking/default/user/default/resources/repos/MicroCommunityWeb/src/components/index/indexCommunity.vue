<template>
  <div class="index-1-left-1">
    <div class="index-title">
      <span>{{ $t('propertyIndex.communityInfo') }}</span>
    </div>
    <div class="stats-card-box">
      <div v-for="(item, index) in stats" :key="index" class="stats-item" >
        <div class="stats-item-line">
          <div class="stats-item-number-describe">{{ $t(`propertyIndex.${item.label}`) }}</div>
          <div class="stats-item-number">{{ indexCommunityViewInfo[item.key] }}</div>
        </div>
      </div>
    </div>
    <div class="car-total-box">
      <div class="car-total-item">
        <div class="car-total-item-title-box">
          <div class="car-total-item-name">{{ $t('propertyIndex.residentReg') }}</div>
          <div class="car-total-item-btn" @click="_toOwner">
            {{ $t('propertyIndex.registerResident') }} >
          </div>
        </div>
        <div class="car-total-item-number">{{ indexCommunityViewInfo.ownerCount }}
          <span class="car-total-item-number-unit">{{ $t('propertyIndex.unit') }}</span>
        </div>
        <img src="/img/index_icon_1.png" class="car-total-item-icon" />
      </div>
      <div class="car-total-item">
        <div class="car-total-item-title-box">
          <div class="car-total-item-name">{{ $t('propertyIndex.vehicle') }}</div>
          <div class="car-total-item-btn" @click="_toCar">
            {{ $t('propertyIndex.viewVehicle') }} >
          </div>
        </div>
        <div class="car-total-item-number">{{ indexCommunityViewInfo.carCount }}
          <span class="car-total-item-number-unit">{{ $t('propertyIndex.unit') }}</span>
        </div>
        <img src="/img/index_icon_2.png" class="car-total-item-icon" />
      </div>
    </div>
  </div>
</template>

<script>
import { getPropertyAssetsIndex } from '@/api/index/propertyIndexApi'

export default {
  name: 'IndexCommunity',
  data() {
    return {
      indexCommunityViewInfo: {
        floorCount: 0,
        roomCount: 0,
        shopCount: 0,
        ownerCount: 0,
        spaceCount: 0,
        carCount: 0,
      },
      stats: [
        { key: 'floorCount', label: 'building', icon: 'el-icon-office-building' },
        { key: 'roomCount', label: 'house', icon: 'el-icon-house' },
        { key: 'shopCount', label: 'shop', icon: 'el-icon-shopping-bag-2' },
        { key: 'spaceCount', label: 'parkingSpace', icon: 'el-icon-truck' }
      ]
    }
  },
  created() {
  },
  methods: {
    _loadPropertyIndexAssets() {
      const param = {
        page: 1,
        row: 10,
        communityId: this.getCommunityId()
      }

      getPropertyAssetsIndex(param)
        .then(res => {
          if (res.code === 0) {
            Object.assign(this.indexCommunityViewInfo, res.data)
          }
        })
        .catch(err => {
          console.error('请求失败处理', err)
        })
    },
    _toOwner() {
      this.$router.push('/pages/property/listOwner?tab=ownerInfo')
    },
    _toCar() {
      this.$router.push('/pages/property/listOwnerCar?tab=ownerCar')
    }
  }
}
</script>

<style lang="scss" scoped>
#app{
  text-align: left !important;
}
.index-1-left-1 {
  background: #fff;
  border-radius: 4px;
  padding: 15px;



  .index-1-left-1-content {
    padding: 50px 0;
    border-bottom: 1px solid #eee;

    > div {
      width: 25%;
      text-align: center;
    }

    .index-number {
      font-size: 24px;
      font-weight: bold;
      color: #333;
    }

    .index-number-describe {
      font-size: 12px;
      color: #999;
    }
  }

  .index-1-left-1-bottom {

    .index-1-left-1-bottom-item {
      width: 40%;
      border-radius: 4px;
      padding: 10px;
      padding-left:30px;
      padding-right:30px;

      .index-name {
        font-size: 16px;
        font-weight: bold;
        color: #333;
      }

      .index-name-ico {
        width: 40px;
        height: 40px;
        background: #e6f7ff;
        border-radius: 50%;
        display: flex;
        align-items: center;
        justify-content: center;
        margin: 10px auto;

        i {
          font-size: 20px;
          color: #1890ff;
        }
      }

      .index-number {
        font-size: 24px;
        font-weight: bold;
        color: #333;

        .index-number-unit {
          font-size: 14px;
          color: #999;
        }
      }

      .index-number-describe {
        font-size: 12px;
        color: #1890ff;
        cursor: pointer;

        &:hover {
          text-decoration: underline;
        }
      }
    }
  }

  .margin-top-sm {
    margin-top: 5px;
  }
}
.stats-card-box{
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 12px;
}
.stats-item{
  background: #FAFAFA;
  border-radius: 6px;
  border: 1px solid #EEEEEE;
}
.stats-item-line{
  margin: 10px 0;
  position: relative;
  padding: 4px 0 11px 26px;
}
.stats-item-line::before{
  content: '';
  display: inline-block;
  width: 3px;
  height: 100%;
  background: #3F8CFF;
  border-radius: 2px;
  position: absolute;
  left: 0;
}
.stats-item-number-describe{
  font-weight: 400;
  font-size: 16px;
  color: #0A1629;
  line-height: 24px;
  margin-bottom: 20px;
  text-align: left;
}
.stats-item-number{
  font-weight: 700;
  font-size: 24px;
  color: #262626;
  line-height: 17px;
  text-align: left;
}
.index-title {
  font-weight: 400;
  font-size: 18px;
  color: #333333;
  line-height: 26px;
  margin-bottom: 20px;
  text-align: left;
}
.car-total-box{
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 12px;
  margin-top: 18px;
}
.car-total-item{
  background: #FFFFFF;
  border-radius: 6px;
  border: 1px solid #EEEEEE;
  padding: 24px 24px 41px 25px;
}
.car-total-item-title-box{
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 20px;
}
.car-total-item-number{
  font-weight: 700;
  font-size: 24px;
  color: #262626;
  line-height: 17px;
  text-align: left;
}
.car-total-item-name{
  font-weight: 500;
  font-size: 16px;
  color: #333333;
  line-height: 23px;
}
.car-total-item-btn{
  font-weight: 400;
  font-size: 16px;
  color: #2271E1;
  line-height: 23px;
  position: relative;
  z-index: 99;
}
.car-total-item{
  position: relative;
}
.car-total-item-icon{
  position: absolute;
  right: 26px;
  bottom: 25px;
  z-index: 0;
}
</style>
