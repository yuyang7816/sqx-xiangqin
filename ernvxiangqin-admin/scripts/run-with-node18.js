'use strict'

const { spawnSync } = require('child_process')
const fs = require('fs')
const path = require('path')

function getMajorVersion (version) {
  return parseInt(String(version).replace(/^v/, '').split('.')[0], 10)
}

function findNvmNodeDir (major) {
  const nvmHome = process.env.NVM_HOME || path.join(process.env.APPDATA || '', 'nvm')
  if (!fs.existsSync(nvmHome)) return null

  const prefix = `v${major}.`
  const dirs = fs.readdirSync(nvmHome)
    .filter(name => name.startsWith(prefix))
    .sort()
    .reverse()

  for (const dir of dirs) {
    const nodeExe = path.join(nvmHome, dir, process.platform === 'win32' ? 'node.exe' : 'bin/node')
    if (fs.existsSync(nodeExe)) {
      return path.dirname(nodeExe)
    }
  }

  return null
}

function run (command, args, env) {
  const result = spawnSync(command, args, {
    cwd: path.join(__dirname, '..'),
    env,
    stdio: 'inherit',
    shell: process.platform === 'win32'
  })

  process.exit(result.status == null ? 1 : result.status)
}

const major = getMajorVersion(process.version)
const args = process.argv.slice(2)

if (!args.length) {
  console.error('[run-with-node18] 缺少要执行的命令')
  process.exit(1)
}

let nodeDir = null
if (major >= 21) {
  nodeDir = findNvmNodeDir(18)
  if (!nodeDir) {
    console.error(`[run-with-node18] 当前 Node ${process.version} 与 webpack-dev-server@2 不兼容。`)
    console.error('请先安装并切换 Node 18：nvm install 18 && nvm use 18')
    process.exit(1)
  }
}

const env = Object.assign({}, process.env, {
  NODE_OPTIONS: [process.env.NODE_OPTIONS, '--openssl-legacy-provider'].filter(Boolean).join(' ')
})

if (nodeDir) {
  const pathKey = process.platform === 'win32' ? 'Path' : 'PATH'
  env[pathKey] = nodeDir + path.delimiter + (env[pathKey] || '')
  console.log(`[run-with-node18] 使用 Node 18 运行: ${args.join(' ')}`)
}

run(args[0], args.slice(1), env)
