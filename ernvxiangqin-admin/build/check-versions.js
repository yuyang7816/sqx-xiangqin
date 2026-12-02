'use strict'
const chalk = require('chalk')
const semver = require('semver')
const packageConfig = require('../package.json')
const { execSync } = require('child_process')

function exec (cmd) {
  return execSync(cmd, { encoding: 'utf8' }).toString().trim()
}

const versionRequirements = [
  {
    name: 'node',
    currentVersion: semver.clean(process.version),
    versionRequirement: packageConfig.engines.node
  }
]

// 仅检测全局/系统 npm（不依赖 shelljs，兼容 Node 18）
try {
  const npmVersion = exec('npm --version')
  if (npmVersion && semver.valid(npmVersion)) {
    versionRequirements.push({
      name: 'npm',
      currentVersion: npmVersion,
      versionRequirement: packageConfig.engines.npm
    })
  }
} catch (e) {
  // npm 不可用时跳过检测，不阻断构建
}

module.exports = function () {
  const warnings = []

  for (let i = 0; i < versionRequirements.length; i++) {
    const mod = versionRequirements[i]

    if (!semver.satisfies(mod.currentVersion, mod.versionRequirement)) {
      warnings.push(mod.name + ': ' +
        chalk.red(mod.currentVersion) + ' should be ' +
        chalk.green(mod.versionRequirement)
      )
    }
  }

  if (warnings.length) {
    console.log('')
    console.log(chalk.yellow('To use this template, you must update following to modules:'))
    console.log()

    for (let i = 0; i < warnings.length; i++) {
      const warning = warnings[i]
      console.log('  ' + warning)
    }

    console.log()
    process.exit(1)
  }
}
