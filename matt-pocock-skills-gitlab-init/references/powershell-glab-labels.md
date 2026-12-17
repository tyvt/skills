# PowerShell patterns for batch `glab label create`

## Avoid (ParserError)

Hashtable literals inside an array often break quoting on Windows PowerShell:

```powershell
# BAD — nested quotes inside @(...) frequently fail
$labels = @(
  @{n='needs-triage'; c='#d9534f'; d='...'}
)
```

## Recommended: pipe + plain names + `#` color

Uniform color when descriptions are omitted:

```powershell
@(
  'needs-triage','needs-info','ready-for-agent','ready-for-human','wontfix',
  'wayfinder:map','wayfinder:research','wayfinder:prototype','wayfinder:grilling','wayfinder:task'
) | ForEach-Object {
  $r = glab label create --name $_ --color '#6699cc' 2>&1
  if ($LASTEXITCODE -ne 0) { Write-Output "FAIL $_`: $r" } else { Write-Output "OK $_" }
}
```

Per-label colors (pipe-separated strings):

```powershell
$specs = @(
  'needs-triage|#d9534f|Maintainer needs to evaluate this issue',
  'needs-info|#f0ad4e|Waiting on reporter for more information',
  'ready-for-agent|#5cb85c|Fully specified ready for an AFK agent',
  'ready-for-human|#5bc0de|Requires human implementation',
  'wontfix|#7f8c8d|Will not be actioned',
  'wayfinder:map|#6699cc|',
  'wayfinder:research|#6699cc|',
  'wayfinder:prototype|#6699cc|',
  'wayfinder:grilling|#6699cc|',
  'wayfinder:task|#6699cc|'
)
foreach ($line in $specs) {
  $p = $line -split '\|', 3
  $name, $color, $desc = $p[0], $p[1], $p[2]
  if ($desc) {
    glab label create --name $name --color $color --description $desc
  } else {
    glab label create --name $name --color $color
  }
}
```

## Fallback: one command per label

If batch still fails, run ten separate `glab label create` lines (easiest to debug). After any failure wave, always:

```powershell
glab label list 2>&1 | Out-String
```

Confirm **Name** column contains all ten names before reporting success.
