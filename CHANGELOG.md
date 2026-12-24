## [0.4.1](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/compare/0.4.0...0.4.1) (2026-12-24)

### Bug Fixes

* **release:** publish to npm through trusted publishing (OIDC) ([#1237](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1237)) ([98d496d](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/98d496d9d7057677aea8c87066a35a94bc796288))

### Build and continuous integration

* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.53 ([#1235](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1235)) ([fb0d30b](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/fb0d30b9828a914527194fd99b4f1d77ba5c1ff3))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.54 ([#1236](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1236)) ([7a8b9a8](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/7a8b9a8a5009fcb606c6e2cae63c7c28599621b4))

## [0.4.0](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/compare/0.3.16...0.4.0) (2026-12-21)

### Dependency updates

* **api-deps:** bump kotlin to 2.5.0, update the supported targets ([5daaaaa](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/5daaaaa3e56a733fd806329a2231aa9ebc7c8bea))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.162 ([#1229](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1229)) ([25ef6cf](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/25ef6cf20cbbfbe9c83ba125b53ea174f2cf2cee))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.163 ([#1230](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1230)) ([e7ed835](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e7ed835d7d8538ec37499727fee71251a29ad09e))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.166 ([#1232](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1232)) ([fd3919b](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/fd3919bdef332207e437890cb4f531c8e46543cd))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.167 ([#1234](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1234)) ([fc7da2e](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/fc7da2e2d91c5055a15ba029c391c8b9cdfa4c50))
* **deps:** update gradle to v9.9.4 ([#1226](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1226)) ([f8bd521](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/f8bd521d0c19b4096876e91b771a0fb458b754d6))
* **deps:** update node.js to v26.15.0 ([#1225](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1225)) ([88a3bf5](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/88a3bf5feee1d18708b31b19a11d78caf35accfd))
* **deps:** update node.js to v26.15.1 ([#1233](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1233)) ([a55df01](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/a55df01ffed5d60535d654f2195a1521fc7e9cb3))
* **deps:** update plugin com.gradle.develocity to v4.6.2 ([#1221](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1221)) ([3d0c7fc](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/3d0c7fcbb53611f618fd58236c9a72a02b38bbc3))
* **deps:** update plugin multijvmtesting to v4.5.15 ([#1222](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1222)) ([e5ceb03](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e5ceb03fd5dd8f06af6187faf6dfffd0f4ad7442))
* **deps:** update plugin multijvmtesting to v4.5.16 ([#1227](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1227)) ([20f0659](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/20f0659c3506a63851480f8beadca0a3d6b41e59))
* **deps:** update plugin publishoncentral to v9.3.5 ([#1224](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1224)) ([2a7bbeb](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/2a7bbebd4466759ea85de3e1c34870c80b85bea9))
* **deps:** update plugin publishoncentral to v9.3.6 ([#1228](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1228)) ([b84cc01](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/b84cc0136d01914f3d15167c31125f16b279f765))
* **deps:** update plugin publishoncentral to v9.4.0 ([#1231](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1231)) ([0134422](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/01344227942b3d19cd57400ddbbaf467abf5571c))

### Build and continuous integration

* default to parallel for Gradle 9.4+ ([6caeddd](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/6caedddf8e15e87a10512895d03c1a807fb8dfa0))

## [0.3.16](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/compare/0.3.15...0.3.16) (2026-12-08)

### Dependency updates

* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.159 ([#1213](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1213)) ([d8c6ea7](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/d8c6ea73fb5360ba07e8bc8cd47b0d9c7c79ed85))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.160 ([#1216](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1216)) ([e9c6223](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e9c6223d493dcc20c70685d27caadb993fa5c315))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.161 ([#1220](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1220)) ([da5de8d](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/da5de8dd9b78a79ae46a98ff8b1714de1559cd8d))
* **deps:** update gradle to v9.9.0 ([#1207](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1207)) ([a6d044c](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/a6d044ccea31100ddc0716310c9d7209081181d7))
* **deps:** update gradle to v9.9.1 ([#1209](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1209)) ([3d556ec](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/3d556ec15c01836b0169b7d896802001b48164f5))
* **deps:** update gradle to v9.9.2 ([#1214](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1214)) ([ae947a2](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/ae947a25a619e5f8162069ecc859f83cb4c6bc1c))
* **deps:** update node.js to v26.13.1 ([#1211](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1211)) ([9738e53](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/9738e530646b3daa4c924454869775837c1d4265))
* **deps:** update node.js to v26.14.0 ([#1218](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1218)) ([78152b7](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/78152b73ce95ea911763c4e6c4b52bd764e2c4bb))
* **deps:** update plugin publishoncentral to v9.3.0 ([#1206](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1206)) ([86e8b2f](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/86e8b2f4a8009fac51350a9ee14dedae87065899))
* **deps:** update plugin publishoncentral to v9.3.1 ([#1208](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1208)) ([ed193c9](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/ed193c967f5aacb757e0fa8c7e76807dc3a5da22))
* **deps:** update plugin publishoncentral to v9.3.2 ([#1210](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1210)) ([7d52dee](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/7d52deec79e177284926751c39c07110adf832d0))
* **deps:** update plugin publishoncentral to v9.3.3 ([#1215](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1215)) ([2167797](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/2167797601caab17d9b6e4816abff1fd6d731bb7))

### Documentation

* **deps:** update plugin dokka to v2.3.1 ([#1223](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1223)) ([3cae03c](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/3cae03c5fef490238edac7201262273e9cc9fa49))

### Build and continuous integration

* add all missing targets ([2f6aaea](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/2f6aaea023bd59177bd715d8f979b277eba20368))
* avoid deprecated delegates ([db70141](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/db70141621810d50edf2b19bc8bafa2a762f5981))
* **deps:** update actions/setup-node action to v7.2.0 ([eaa7731](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/eaa77317af2b1148b35f99c9c36dcc87796a99ef))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.52 ([#1212](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1212)) ([7e98b6a](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/7e98b6a6806a226f59579bb47b451b34d65d2917))
* disable the production of binaries that are not shipped on Central ([7ae5908](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/7ae590803500a127c220384ca1b0eb7ee2731f9c))
* enable overwriting of existing git hooks during creation ([aec14a1](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/aec14a14f6fd30d0da4a5a68d3550f51832241a7))
* modernize the kotlin build configuration ([07ef27e](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/07ef27e0768a41d4bd6200b5badedff4bd6b1d7a))
* use https as url protocol ([de77772](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/de777722c85aa78d8a60bc3ceefea3eecd3b9405))

### General maintenance

* import the Alchemist's .editorconfig ([ad3a0ef](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/ad3a0ef41c160e5601fd214692e6660883fd7f9e))

## [0.3.15](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/compare/0.3.14...0.3.15) (2026-11-06)

### Dependency updates

* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.158 ([#1204](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1204)) ([c25965f](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/c25965fb9ddc5f0589a36c65eeccc2c0235c8fac))
* **deps:** update gradle to v9.8.2 ([63c4a6e](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/63c4a6e5c91d27a72a4d96a647a3236c59ce414c))
* **deps:** update node.js to v24.22.0 ([2a4387d](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/2a4387df71119604795c15a8c726ef8f6eae2bd4))
* **deps:** update node.js to v24.22.1 ([cb32d1c](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/cb32d1c91050ac1c855947f7029e15ca112bdf93))
* **deps:** update node.js to v24.22.2 ([#1201](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1201)) ([2df77dd](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/2df77dd32f88595699f7ac027a5f4e9224699c7e))
* **deps:** update node.js to v26 ([#1202](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1202)) ([7d9dd30](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/7d9dd30bcaed069d5855f40497086a89179f862a))
* **deps:** update plugin com.gradle.develocity to v4.6.1 ([#1193](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1193)) ([d41deda](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/d41deda9f7339e3c55ae133296d2ed2b0145835b))
* **deps:** update plugin gitsemver to v7.0.25 ([9bf09e2](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/9bf09e2b9300441c76ece67bd0613c015e58fa3d))
* **deps:** update plugin gitsemver to v7.2.0 ([18818f6](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/18818f66ce44b330452e1829bfe005f365e0f6fd))
* **deps:** update plugin gitsemver to v7.3.0 ([b7bdc29](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/b7bdc29e6c2858998c3f9e5e2cab99a902cad9f9))
* **deps:** update plugin kotlin-qa to v1.10.2 ([#1189](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1189)) ([0e1ce00](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/0e1ce00ff930bf04dfe8d23a6f550aa82401be0c))
* **deps:** update plugin multijvmtesting to v4.5.11 ([021bb04](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/021bb041802a5ec9009d11815cba8f93aa462ccb))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.1.27 ([#1186](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1186)) ([8fc3a08](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/8fc3a08836798217d471bf596a9c43b81d79613e))
* **deps:** update plugin publishoncentral to v9.2.15 ([#1194](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1194)) ([9c4386a](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/9c4386a0e43372a1040f70727e575f607b8d2da7))

### Documentation

* **deps:** update plugin dokka to v2.3.0 ([0b78a3c](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/0b78a3c127ae9c5c04decb6928b5d39ecc5401b8))

### Build and continuous integration

* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.49 ([2c38c9b](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/2c38c9b9ab9bb932dacfb77efd929b26affcad32))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.50 ([efcd1e1](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/efcd1e10c46a9d905b42254101018eac63fcb3d9))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.51 ([#1203](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1203)) ([daa866a](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/daa866a4be4c38480b682153b9d739abb4f42cf4))
* **deps:** update dependency macos github actions runner to v26 ([1282ec9](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/1282ec9503afbe6e84b414ceaca7c434f413819b))
* **deps:** update dependency ubuntu github actions runner to v26 ([#1192](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1192)) ([ccf86a7](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/ccf86a70250cb7577dcde01445fad8360ec61f3a))

## [0.3.14](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/compare/0.3.13...0.3.14) (2026-10-08)

### Dependency updates

* **core-deps:** update dependency org.jetbrains.kotlin.multiplatform to v2.4.21 ([9166e1d](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/9166e1d98d5ddb467768903ed5de37e610ac8e29))
* **deps:** update gradle to v9.8.0 ([#1170](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1170)) ([256423a](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/256423ad065dff6fb8b67f8bdb292fec0b8c15ad))
* **deps:** update gradle to v9.8.1 ([3528ec4](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/3528ec45c819c82c148fa02d319b07e472d6ea1a))
* **deps:** update node.js to v24.21.0 ([#1162](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1162)) ([f7df3a2](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/f7df3a23602a4e96d0c7fc74ab4f9126d89a24ba))
* **deps:** update plugin com.gradle.develocity to v4.5.1 ([#1160](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1160)) ([6a9f8c3](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/6a9f8c39b95b54c200cb636c0e8bf5dc27ceda70))
* **deps:** update plugin com.gradle.develocity to v4.6.0 ([#1171](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1171)) ([10e3bc3](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/10e3bc30522b0b863e0ff39dfaec7a43b4d8e17d))
* **deps:** update plugin gitsemver to v7.0.24 ([#1158](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1158)) ([18a8d35](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/18a8d358ae2c5a591d675584c66dc186a6ed3439))
* **deps:** update plugin kotlin-qa to v1.10.0 ([#1174](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1174)) ([619ce80](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/619ce80a25478e687acab35af8ec449a7f44194b))
* **deps:** update plugin kotlin-qa to v1.10.1 ([#1178](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1178)) ([5099ca5](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/5099ca5272468a141e4677c83b02b503362cbd5b))
* **deps:** update plugin kotlin-qa to v1.9.1 ([#1163](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1163)) ([7dc7d02](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/7dc7d027518fe9f8c6f299859cb608125e0f9f15))
* **deps:** update plugin kotlin-qa to v1.9.2 ([#1164](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1164)) ([6936177](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/6936177edb2bddabfceee479a2f8a946be9e88ba))
* **deps:** update plugin kotlin-qa to v1.9.3 ([c5ec058](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/c5ec0587eb34ad6e26180101af78e952f08acb02))
* **deps:** update plugin multijvmtesting to v4.5.10 ([622696c](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/622696cfdf605e036be168f791054e0106693fc9))
* **deps:** update plugin multijvmtesting to v4.5.7 ([#1165](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1165)) ([ccdf9e9](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/ccdf9e9e42d181ebd88cc3df3524bab0d0c65a7b))
* **deps:** update plugin multijvmtesting to v4.5.8 ([#1176](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1176)) ([9bb4f32](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/9bb4f3277dd6b83fbdc7ef48ef006b83e4a4e834))
* **deps:** update plugin multijvmtesting to v4.5.9 ([#1181](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1181)) ([09d94ca](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/09d94ca311de554dd79ee60389e49789526b1650))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.1.24 ([#1159](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1159)) ([56dd933](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/56dd93313560f2a7d70e0ac8890f688d81b9737a))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.1.25 ([#1173](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1173)) ([cd72b70](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/cd72b70b2a5f5b9232d36e7a40df0d26396af726))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.1.26 ([e8bc855](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e8bc8559a5ce2514af71ad2886f65f9eb2674c42))
* **deps:** update plugin publishoncentral to v9.2.12 ([#1172](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1172)) ([9bc5c21](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/9bc5c218ec758c5b27a1aa9029c34af549c9d3f2))
* **deps:** update plugin publishoncentral to v9.2.14 ([490c589](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/490c5896ee0247277dca383f5e147e004b297298))

### Build and continuous integration

* **deps:** update actions/setup-node action to v7.1.0 ([75fcd92](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/75fcd924689c20a838b25a6a9ad9198475ec7aee))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.45 ([#1161](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1161)) ([889202b](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/889202b206fc9539a3d5a7bdd1f44b866e6d82fa))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.46 ([#1166](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1166)) ([bef50c9](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/bef50c9e5037de388b75b9426562c57d2f05ef1d))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.47 ([#1168](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1168)) ([51683c6](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/51683c6774e5923f61baa25b2b2e1c99640b7641))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.48 ([#1175](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1175)) ([bae0565](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/bae056525813c41c73b18cf2b4be3582df5d4cfb))
* **deps:** update dependency ubuntu to v26 ([#1167](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1167)) ([a86dcc0](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/a86dcc0c9e76e921bf78868642c771bc1dcbfe44))

## [0.3.13](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/compare/0.3.12...0.3.13) (2026-09-07)

### Dependency updates

* **core-deps:** update dependency org.jetbrains.kotlin.multiplatform to v2.4.20 ([#1156](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1156)) ([3b03a43](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/3b03a43a5c56de80b405ed8b80f2bb9e5aafac62))
* **deps:** update gradle to v9.7.0 ([#1144](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1144)) ([aa5e1ca](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/aa5e1ca7b9f873e9838d915b5d213f255fcd88de))
* **deps:** update gradle to v9.7.1 ([#1149](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1149)) ([630f645](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/630f645df4760363bb93c19d55ae29b9ea02a8f7))
* **deps:** update node.js to v24.18.1 ([#1140](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1140)) ([c93230d](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/c93230db42ecebaecef4857bf2e2b79219acd563))
* **deps:** update node.js to v24.19.0 ([#1143](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1143)) ([430e3c0](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/430e3c0fcef7c248f7a5c39dddd2c1a224c204be))
* **deps:** update node.js to v24.20.0 ([#1155](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1155)) ([3232218](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/323221802979a8e6093a62d3c4bd7140f4ebc665))
* **deps:** update plugin gitsemver to v7.0.23 ([#1137](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1137)) ([b052aa5](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/b052aa5b43640aa6a588544c658bb15b921c79da))
* **deps:** update plugin kotlin-qa to v1.9.0 ([bd54fbf](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/bd54fbfd8a894e392c948d4d05dffb72c53a74ea))
* **deps:** update plugin multijvmtesting to v4.5.4 ([#1136](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1136)) ([960450b](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/960450b43ce6f4b3ef183937c41c96449ea59041))
* **deps:** update plugin multijvmtesting to v4.5.5 ([#1145](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1145)) ([8b261ae](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/8b261aebcce8f7338f5278f3076c7fb7a76bff26))
* **deps:** update plugin multijvmtesting to v4.5.6 ([#1150](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1150)) ([253b657](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/253b657766b828822117f5e20c3d51992a4b17e7))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.1.22 ([#1146](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1146)) ([4788e9e](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/4788e9e093b0af360416c058db7aef4afe38d6cb))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.1.23 ([#1151](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1151)) ([67ec251](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/67ec251c6638e49e0c16a10043cb532a8f57e146))
* **deps:** update plugin publishoncentral to v9.2.10 ([#1152](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1152)) ([42fd803](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/42fd803b546b5bf96c40791a1dbb314ba1c538e6))
* **deps:** update plugin publishoncentral to v9.2.11 ([#1157](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1157)) ([c412294](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/c4122946bee99447dfbd29724d3e73112de7cdb1))
* **deps:** update plugin publishoncentral to v9.2.9 ([#1147](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1147)) ([db52524](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/db5252492b56e2812ec2f40fbaf92cd2f87e3f2b))
* **deps:** update plugin tasktree to v4.0.2 ([#1148](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1148)) ([ec717bf](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/ec717bf6f5e71e841f0a43fdc64e714633a46092))

### Build and continuous integration

* **deps:** update actions/checkout action to v7.0.1 ([#1139](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1139)) ([dcb0ffa](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/dcb0ffa84f27ede6ed20b380c914d23c4da158b3))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.41 ([#1138](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1138)) ([3471831](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/347183137b0405642659fda13eaec616eb9aab56))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.42 ([#1141](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1141)) ([8de8e92](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/8de8e92c80f4dd78a99a00d94601febeac2b5702))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.43 ([#1142](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1142)) ([ffdb872](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/ffdb872ad2edf3326140ad68024505fd9dee3bdc))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.44 ([61e4925](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/61e49259f1457ca68b6e9b7d9d57563b7b2d9c83))

## [0.3.12](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/compare/0.3.11...0.3.12) (2026-07-14)

### Dependency updates

* **core-deps:** update dependency org.jetbrains.kotlin.multiplatform to v2.4.10 ([#1132](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1132)) ([8dab661](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/8dab661f6536b558e6d9308b807cad0fcfb434ee))
* **deps:** update gradle to v9.6.0 ([#1115](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1115)) ([bac14dd](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/bac14dd191bb1ab93a2464e6c8166e62b8587e89))
* **deps:** update gradle to v9.6.1 ([#1122](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1122)) ([a6d118d](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/a6d118dc3f042f5512795e50b437f0c516d6b5f8))
* **deps:** update node.js to v24.17.0 ([#1118](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1118)) ([a572395](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/a572395d06d8e735003d03889d4c8119e07ae933))
* **deps:** update node.js to v24.18.0 ([#1121](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1121)) ([f25c631](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/f25c63150482b16b003f5bad20981878706d57e0))
* **deps:** update plugin com.gradle.develocity to v4.4.3 ([#1111](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1111)) ([75a6e33](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/75a6e33aa0fc33b3f7ae249b47b8ee018d524b25))
* **deps:** update plugin com.gradle.develocity to v4.5.0 ([#1128](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1128)) ([552d11d](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/552d11d65fbd6f9ccc57124a29c03979b77f6ecb))
* **deps:** update plugin gitsemver to v7.0.21 ([#1109](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1109)) ([8726b84](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/8726b8486d48d53d40af69b3a685289345faeadf))
* **deps:** update plugin gitsemver to v7.0.22 ([#1110](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1110)) ([b2fb804](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/b2fb804f3b9650da168b627c9f96916574ba5acb))
* **deps:** update plugin kotlin-qa to v1.7.1 ([#1106](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1106)) ([5a023ef](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/5a023ef67f33c66aefe9935863311bde4269e9c8))
* **deps:** update plugin kotlin-qa to v1.8.0 ([#1127](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1127)) ([1ee93f6](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/1ee93f6ac93232b58d430d61341783a8711906c8))
* **deps:** update plugin kotlin-qa to v1.8.1 ([#1133](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1133)) ([2ca940e](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/2ca940e3abaf172fa7784a3666762797cb2fd733))
* **deps:** update plugin multijvmtesting to v4.5.1 ([#1103](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1103)) ([2d920f6](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/2d920f68483ee126bc879e9aca1c2da80e55066d))
* **deps:** update plugin multijvmtesting to v4.5.2 ([#1116](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1116)) ([d20b6c0](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/d20b6c0f9e0b90ffa9d35b50f3b21a3c90bb9331))
* **deps:** update plugin multijvmtesting to v4.5.3 ([#1123](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1123)) ([47442aa](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/47442aa2984dee5fd1d40a1b08e807105ebad728))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.1.18 ([#1104](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1104)) ([e1e7cb2](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e1e7cb27542b3ba3333095a2e4dc5eb1dc84acb6))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.1.19 ([#1114](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1114)) ([6960ac1](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/6960ac18087c018c7253d890db75c1d81319baea))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.1.20 ([#1124](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1124)) ([b6ff2c8](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/b6ff2c872219c89d1834e98aafac812af24d576e))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.1.21 ([#1135](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1135)) ([3c46691](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/3c4669181a045abb243517155e7e46f5ae8b6c61))
* **deps:** update plugin publishoncentral to v9.2.5 ([#1105](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1105)) ([0fb8f8b](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/0fb8f8beb4dc870143f6b1288ea28ca76a62044e))
* **deps:** update plugin publishoncentral to v9.2.6 ([#1117](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1117)) ([0976a89](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/0976a89a90997b011579513a1542ac1bf43db0f4))
* **deps:** update plugin publishoncentral to v9.2.7 ([#1125](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1125)) ([028d1d3](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/028d1d33fdc59d23f9a613bbc3a119b2b7216a40))
* **deps:** update plugin publishoncentral to v9.2.8 ([#1134](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1134)) ([c636254](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/c636254be9d16ae6b9dcc3f2dc734fa5ad7f3393))

### Build and continuous integration

* **deps:** update actions/checkout action to v7 ([#1113](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1113)) ([db55750](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/db55750203a5240135d565374c5a84d5f26b2773))
* **deps:** update actions/setup-node action to v6.5.0 ([#1130](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1130)) ([fd1624e](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/fd1624ecafbf182a7e6651a46d85b0c1c226d553))
* **deps:** update actions/setup-node action to v7 ([#1131](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1131)) ([515ea78](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/515ea7865a6eae6170e1d2962f574ccbfb5e66b7))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.34 ([#1107](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1107)) ([ce4ede4](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/ce4ede4e6b8981bb31a3270263a6961d5617f580))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.35 ([#1108](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1108)) ([c6e5edd](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/c6e5edd1c79cc50c1c5ea557e53eedff657b9bef))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.36 ([#1112](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1112)) ([ab67827](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/ab678274f8298939a714af3a22d93ab6a36dc41b))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.37 ([#1119](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1119)) ([f40e1db](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/f40e1dbc4f7d3fadbf5dbd80f832b8be4d2b54a1))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.38 ([#1120](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1120)) ([9d0ce54](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/9d0ce54652b39ad9aae95931b4a6691dba4b452b))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.39 ([#1126](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1126)) ([095d81b](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/095d81b15b85e473b14a9fe6320e8cdc93329343))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.40 ([#1129](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1129)) ([e63b035](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e63b0358ea9aa58503a97bd907ff9e85a4d45edc))

## [0.3.11](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/compare/0.3.10...0.3.11) (2026-06-03)

### Dependency updates

* **core-deps:** update kotlin monorepo to v2.4.0 ([#1102](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1102)) ([7aa8ff5](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/7aa8ff5f1cbbb1fa0d597a2c2afb1c321bd678d6))
* **deps:** update gradle to v9.5.0 ([#1080](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1080)) ([3ff2cf6](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/3ff2cf6ce21653c7f86201aaf0ee9d800ed52ee9))
* **deps:** update gradle to v9.5.1 ([#1087](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1087)) ([ef2ff3f](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/ef2ff3fcb8fb79c9721d577c7d61729ab6dc5d4f))
* **deps:** update node.js to v24.16.0 ([#1096](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1096)) ([2b98ed8](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/2b98ed8e72c6e78e78f19265aedcf9e23af2eaa5))
* **deps:** update plugin com.gradle.develocity to v4.4.2 ([#1099](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1099)) ([e0f4771](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e0f477164a6a724a631f3bd9ba804ff87454202a))
* **deps:** update plugin gitsemver to v7.0.18 ([#1078](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1078)) ([6147559](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/614755970156359b31da66a015111e4f5761ac0f))
* **deps:** update plugin gitsemver to v7.0.19 ([#1088](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1088)) ([fff094c](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/fff094c792485ceee5363259c8aaeef922d8a3f2))
* **deps:** update plugin gitsemver to v7.0.20 ([#1095](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1095)) ([72918e9](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/72918e97d7a604ada081368191b6dbe9a53d3bbf))
* **deps:** update plugin kotlin-qa to v1.5.1 ([#1076](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1076)) ([adea090](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/adea09060c4114c9cbc79630ee42dc71e66f42e8))
* **deps:** update plugin kotlin-qa to v1.6.0 ([#1077](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1077)) ([29b5c9b](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/29b5c9be3b3e94d3aba6ff479021956a0a323e19))
* **deps:** update plugin kotlin-qa to v1.6.1 ([#1082](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1082)) ([9d409d7](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/9d409d7575f82b9839119b7344a9c85cc726824d))
* **deps:** update plugin kotlin-qa to v1.6.2 ([#1089](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1089)) ([82c960a](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/82c960a138f31a557a450d24c36bdc044437f416))
* **deps:** update plugin kotlin-qa to v1.7.0 ([#1100](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1100)) ([42b6a2e](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/42b6a2e1eb5a056af1b6c4b36b3de838fa22c67d))
* **deps:** update plugin multijvmtesting to v4.3.3 ([#1083](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1083)) ([e842a5a](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e842a5a50fe73598a46d85b6f6192a4310f901d7))
* **deps:** update plugin multijvmtesting to v4.3.4 ([#1084](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1084)) ([110da93](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/110da93f26fa6c9f55e8a5707d1d1f6488ce22bb))
* **deps:** update plugin multijvmtesting to v4.3.5 ([#1085](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1085)) ([251cce8](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/251cce86939e051113fb37de645d95c6bd3ad353))
* **deps:** update plugin multijvmtesting to v4.3.6 ([#1090](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1090)) ([6f09f2e](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/6f09f2edecb986f069889452badcf1efa252df99))
* **deps:** update plugin multijvmtesting to v4.5.0 ([#1098](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1098)) ([5f42c28](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/5f42c28e8f3627e9a4b3554b95d5417bd0a79214))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.1.16 ([#1079](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1079)) ([f32d4d3](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/f32d4d385428a509a19c986b1c45b851bdc65001))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.1.17 ([#1091](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1091)) ([96155a6](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/96155a6a76b0165487eca8711c954322cc749c52))
* **deps:** update plugin publishoncentral to v9.2.2 ([#1081](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1081)) ([2e89004](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/2e89004ff86b2264cd28f03e1273b9e098341519))
* **deps:** update plugin publishoncentral to v9.2.3 ([#1086](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1086)) ([3ee77eb](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/3ee77eb1731763a275ef2eb169b393af5aee63c9))
* **deps:** update plugin publishoncentral to v9.2.4 ([#1092](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1092)) ([36ccc40](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/36ccc40254134e671dd842e9334d1dca6ac1af52))

### Build and continuous integration

* **deps:** update actions/checkout action to v6.0.3 ([#1101](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1101)) ([7a451ff](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/7a451ff7cf9904c9ce07443083baf67a8ff951c3))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.33 ([#1094](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1094)) ([5a21006](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/5a21006c5a27c8517ccdbc4b06f7a43151b0dee3))
* **deps:** update dependency macos to v26 ([#1093](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1093)) ([f040375](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/f0403758c10264bb668668725078eb0de3217a49))

## [0.3.10](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/compare/0.3.9...0.3.10) (2026-04-23)

### Dependency updates

* **core-deps:** update dependency org.jetbrains.kotlin.multiplatform to v2.3.21 ([#1072](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1072)) ([0025255](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/002525503b0d945f60235f2055eb2b48f9f571b9))
* **deps:** update node.js to v24.14.1 ([#1058](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1058)) ([ba4f9b2](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/ba4f9b22b185df3b26c8cfd13a6e4857c12b8f9f))
* **deps:** update node.js to v24.15.0 ([#1063](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1063)) ([66b1653](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/66b1653e23e022cc6ccfaea5928d4adeffd312e0))
* **deps:** update plugin com.gradle.develocity to v4.4.1 ([#1068](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1068)) ([3e86284](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/3e862840b2be97b8224f4be1012ab8cf6b5d19e1))
* **deps:** update plugin gitsemver to v7.0.16 ([#1054](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1054)) ([29f84f3](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/29f84f3ab012a5d724fb6bbc4934925a9f0d5308))
* **deps:** update plugin gitsemver to v7.0.17 ([#1074](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1074)) ([e190135](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e1901357f6c1c981973a27c6433cafdb86073b69))
* **deps:** update plugin kotlin-qa to v1.3.2 ([#1055](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1055)) ([1f15d5a](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/1f15d5a9775e388729fd0e3415840a48b21919ff))
* **deps:** update plugin kotlin-qa to v1.4.0 ([#1060](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1060)) ([3a19535](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/3a19535cc9a31036d760f620fa43c28bf17bb28e))
* **deps:** update plugin kotlin-qa to v1.4.1 ([#1069](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1069)) ([9d00c2d](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/9d00c2da92ec65e5425d093a2fbd5f88f701d8cd))
* **deps:** update plugin kotlin-qa to v1.5.0 ([#1070](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1070)) ([2360c2f](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/2360c2fd40a4b054b88f386695d8053330b4b674))
* **deps:** update plugin npm-publish to v4.1.11 ([#1056](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1056)) ([e474066](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e474066a1c6970941e77dcc12252c758de9c22d2))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.1.13 ([#1065](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1065)) ([6ee9937](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/6ee99370bb0e2af014fb2c9a01d247ba03407916))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.1.14 ([#1066](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1066)) ([38c9041](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/38c90415d59a9ae1157c2808e56b7bdb90ada00f))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.1.15 ([#1073](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1073)) ([0d14ee5](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/0d14ee5516deef943198b6c3cf2bf2884b5c5067))
* **deps:** update plugin publishoncentral to v9.1.15 ([#1064](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1064)) ([40522a3](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/40522a34590646515f6e72fd88a61691565a73dc))
* **deps:** update plugin publishoncentral to v9.2.0 ([#1071](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1071)) ([67d1838](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/67d1838327fe9d183040fa4034abf0fab45d912f))
* **deps:** update plugin publishoncentral to v9.2.1 ([#1075](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1075)) ([6bf7c45](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/6bf7c45bc914becf54f63404d89fda666770cfd3))

### Build and continuous integration

* **deps:** update actions/setup-node action to v6.4.0 ([#1067](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1067)) ([8424e01](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/8424e014489a58f3acd2a4643215259801e764bd))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.29 ([#1057](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1057)) ([4ea9c34](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/4ea9c346915cc4d43a24ba1ababe457596773f39))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.30 ([#1059](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1059)) ([0c5724f](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/0c5724f1ade48e7553f6ed3f847a89754409bb2d))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.31 ([#1061](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1061)) ([ddce111](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/ddce111134d3c873da8fab98b15fb64ae1311dc0))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.32 ([#1062](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1062)) ([66be626](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/66be626d8a2c28c7333547cc491940e04a384ddc))

### General maintenance

* **release:** 0.3.10 [skip ci] ([a317401](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/a31740146a91b9272e5b8cc559ba568a396bf7c2)), closes [#1072](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1072) [#1058](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1058) [#1063](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1063) [#1068](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1068) [#1054](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1054) [#1074](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1074) [#1055](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1055) [#1060](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1060) [#1069](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1069) [#1070](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1070) [#1056](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1056) [#1065](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1065) [#1066](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1066) [#1073](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1073) [#1064](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1064) [#1071](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1071) [#1067](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1067) [#1057](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1057) [#1059](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1059) [#1061](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1061) [#1062](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1062)

## [0.3.10](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/compare/0.3.9...0.3.10) (2026-04-23)

### Dependency updates

* **core-deps:** update dependency org.jetbrains.kotlin.multiplatform to v2.3.21 ([#1072](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1072)) ([0025255](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/002525503b0d945f60235f2055eb2b48f9f571b9))
* **deps:** update node.js to v24.14.1 ([#1058](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1058)) ([ba4f9b2](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/ba4f9b22b185df3b26c8cfd13a6e4857c12b8f9f))
* **deps:** update node.js to v24.15.0 ([#1063](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1063)) ([66b1653](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/66b1653e23e022cc6ccfaea5928d4adeffd312e0))
* **deps:** update plugin com.gradle.develocity to v4.4.1 ([#1068](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1068)) ([3e86284](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/3e862840b2be97b8224f4be1012ab8cf6b5d19e1))
* **deps:** update plugin gitsemver to v7.0.16 ([#1054](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1054)) ([29f84f3](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/29f84f3ab012a5d724fb6bbc4934925a9f0d5308))
* **deps:** update plugin gitsemver to v7.0.17 ([#1074](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1074)) ([e190135](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e1901357f6c1c981973a27c6433cafdb86073b69))
* **deps:** update plugin kotlin-qa to v1.3.2 ([#1055](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1055)) ([1f15d5a](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/1f15d5a9775e388729fd0e3415840a48b21919ff))
* **deps:** update plugin kotlin-qa to v1.4.0 ([#1060](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1060)) ([3a19535](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/3a19535cc9a31036d760f620fa43c28bf17bb28e))
* **deps:** update plugin kotlin-qa to v1.4.1 ([#1069](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1069)) ([9d00c2d](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/9d00c2da92ec65e5425d093a2fbd5f88f701d8cd))
* **deps:** update plugin kotlin-qa to v1.5.0 ([#1070](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1070)) ([2360c2f](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/2360c2fd40a4b054b88f386695d8053330b4b674))
* **deps:** update plugin npm-publish to v4.1.11 ([#1056](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1056)) ([e474066](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e474066a1c6970941e77dcc12252c758de9c22d2))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.1.13 ([#1065](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1065)) ([6ee9937](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/6ee99370bb0e2af014fb2c9a01d247ba03407916))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.1.14 ([#1066](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1066)) ([38c9041](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/38c90415d59a9ae1157c2808e56b7bdb90ada00f))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.1.15 ([#1073](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1073)) ([0d14ee5](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/0d14ee5516deef943198b6c3cf2bf2884b5c5067))
* **deps:** update plugin publishoncentral to v9.1.15 ([#1064](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1064)) ([40522a3](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/40522a34590646515f6e72fd88a61691565a73dc))
* **deps:** update plugin publishoncentral to v9.2.0 ([#1071](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1071)) ([67d1838](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/67d1838327fe9d183040fa4034abf0fab45d912f))

### Build and continuous integration

* **deps:** update actions/setup-node action to v6.4.0 ([#1067](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1067)) ([8424e01](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/8424e014489a58f3acd2a4643215259801e764bd))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.29 ([#1057](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1057)) ([4ea9c34](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/4ea9c346915cc4d43a24ba1ababe457596773f39))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.30 ([#1059](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1059)) ([0c5724f](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/0c5724f1ade48e7553f6ed3f847a89754409bb2d))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.31 ([#1061](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1061)) ([ddce111](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/ddce111134d3c873da8fab98b15fb64ae1311dc0))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.32 ([#1062](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1062)) ([66be626](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/66be626d8a2c28c7333547cc491940e04a384ddc))

## [0.3.9](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/compare/0.3.8...0.3.9) (2026-03-26)

### Dependency updates

* **deps:** update gradle to v9.4.1 ([#1047](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1047)) ([a6b5cd6](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/a6b5cd6e0b9aeddab751edbdf82c6d03f937f536))
* **deps:** update plugin com.gradle.develocity to v4.4.0 ([#1052](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1052)) ([68f2e45](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/68f2e4579639cff083e8e1efc3d41e090015b3f2))
* **deps:** update plugin gitsemver to v7.0.15 ([#1048](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1048)) ([0477b90](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/0477b9014cd320f9c77b0da635631dec1414a913))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.1.12 ([#1049](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1049)) ([50e2981](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/50e2981a8d8fdfb9c3fe9c889e20829267ce9718))
* **deps:** update plugin publishoncentral to v9.1.14 ([#1046](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1046)) ([129053e](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/129053e5b308112558c67592ad9abf50fdc51090))

### Documentation

* **deps:** update plugin dokka to v2.2.0 ([#1053](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1053)) ([850b802](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/850b8027757d02257117ed00503bdad6f6d18c9c))

### Build and continuous integration

* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.27 ([#1050](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1050)) ([d4fe865](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/d4fe86557dcb3c191cb450b1f36495d36314847d))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.28 ([#1051](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1051)) ([de361b0](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/de361b079ba69f2c68fb8008066cde622477ac7e))

## [0.3.8](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/compare/0.3.7...0.3.8) (2026-03-19)

### Dependency updates

* **core-deps:** update dependency org.jetbrains.kotlin.multiplatform to v2.3.20 ([#1043](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1043)) ([4b9ac53](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/4b9ac53100b9f6d2e6688e08dc75ffdbd20155f8))
* **deps:** update gradle to v9.4.0 ([#1039](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1039)) ([60c90ad](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/60c90add25d8aeb543be07002bbb077de354beef))
* **deps:** update node.js to v24.14.0 ([#1036](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1036)) ([4de0306](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/4de0306430862100360313f1cfc40b92489d00ff))
* **deps:** update plugin gitsemver to v7.0.12 ([#1032](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1032)) ([dc5e45a](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/dc5e45a75ca78fe9f0213b2ba4f565bce02c0590))
* **deps:** update plugin gitsemver to v7.0.13 ([#1040](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1040)) ([a243f1e](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/a243f1e983787e3cb637a5c1e6b668a2e5840410))
* **deps:** update plugin kotlin-qa to v0.101.1 ([#1030](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1030)) ([b9a0432](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/b9a0432e885813b79ce0434061abe4de49afa494))
* **deps:** update plugin kotlin-qa to v1 ([#1031](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1031)) ([45ccbd8](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/45ccbd8aec8718ea1cb630da9ad4a9bd26c33430))
* **deps:** update plugin kotlin-qa to v1.0.1 ([#1034](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1034)) ([5001183](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/500118350bca291a13e38334f39d3d3d4a9f85f0))
* **deps:** update plugin kotlin-qa to v1.1.0 ([#1038](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1038)) ([6e6c75c](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/6e6c75cbfadda79945f53858f70e92057f155508))
* **deps:** update plugin kotlin-qa to v1.2.0 ([#1042](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1042)) ([8dfb54e](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/8dfb54e7606ca0b56e4e89b9b77c77257febb2cf))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.1.10 ([#1041](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1041)) ([30b2797](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/30b2797c624c3c77a0d60670d02ef7a39998dc82))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.1.11 ([#1044](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1044)) ([9c9f721](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/9c9f721ddf7a62778d6a8b2f6dfc9223bb9fa89b))
* **deps:** update plugin publishoncentral to v9.1.13 ([#1033](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1033)) ([af0f8f0](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/af0f8f082572da25cd2c851bb4c8b0bf18178ee1))

### Build and continuous integration

* **deps:** update actions/setup-node action to v6.3.0 ([#1037](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1037)) ([83187eb](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/83187ebf860434cd5c1a4dde129fa6000fe08951))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.24 ([#1035](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1035)) ([dc26104](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/dc26104d3b20231711536ca86d4b34c58a0d2106))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.26 ([#1045](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1045)) ([a8a4de3](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/a8a4de3afe0ce06ccec9f809efc8cb8cc075b926))

## [0.3.7](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/compare/0.3.6...0.3.7) (2026-02-12)

### Dependency updates

* **core-deps:** update dependency org.jetbrains.kotlin.multiplatform to v2.3.10 ([#1027](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1027)) ([ca4767c](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/ca4767ca0a75323a8be7ad737c6c294fc68fe81c))
* **deps:** update gradle to v9.3.0 ([#1005](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1005)) ([72e193b](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/72e193b02612745b3f5b65ffced70cacf97ff992))
* **deps:** update gradle to v9.3.1 ([#1019](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1019)) ([a2fecfe](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/a2fecfeb2a3113848babff6a13e57eb1866b0739))
* **deps:** update node.js to v24.13.0 ([#1001](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1001)) ([3e311db](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/3e311db6d999ef6d81f37d067bd7d5421d8de242))
* **deps:** update node.js to v24.13.1 ([#1029](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1029)) ([29f9314](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/29f93145b276c1ab4820701b924ffb819ff68b22))
* **deps:** update plugin com.gradle.develocity to v4.3.1 ([#1003](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1003)) ([1048e62](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/1048e62f107f32649f4bf85646c6f6380dddb637))
* **deps:** update plugin com.gradle.develocity to v4.3.2 ([#1016](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1016)) ([8d3a173](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/8d3a1732dfb2b304a9fb3e8da79d8b5a68999cde))
* **deps:** update plugin gitsemver to v7.0.10 ([#1015](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1015)) ([f5c0942](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/f5c09426d10767ae1a5ea9f87ff8b7710d2389eb))
* **deps:** update plugin gitsemver to v7.0.11 ([#1020](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1020)) ([20b2a32](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/20b2a327fb1991e1b84ce1ad43dcce94d878f701))
* **deps:** update plugin gitsemver to v7.0.9 ([#1006](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1006)) ([936184f](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/936184f546be12b7d6c80961d8232d97bb1112f8))
* **deps:** update plugin kotlin-qa to v0.100.0 ([#999](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/999)) ([eac0403](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/eac0403fce8787a09bbda937c583ce678994e65c))
* **deps:** update plugin kotlin-qa to v0.100.1 ([#1008](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1008)) ([080e466](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/080e466be877ee6b11151f553b9d85cd055db207))
* **deps:** update plugin kotlin-qa to v0.100.2 ([#1011](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1011)) ([745c800](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/745c8004cb6b0102a7c7a9b70815e25562adbad6))
* **deps:** update plugin kotlin-qa to v0.100.3 ([#1021](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1021)) ([dc921be](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/dc921bed4ec9c5cbefb8d1a54f1db5743b5ed3fc))
* **deps:** update plugin kotlin-qa to v0.101.0 ([#1025](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1025)) ([9c57d3c](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/9c57d3c64e0f501c9a31bec5f1dae923c428a2f0))
* **deps:** update plugin npm-publish to v4.1.10 ([#1022](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1022)) ([9c7dbef](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/9c7dbef032ab7d9c9a0d9ef9b82ac4f653e7a939))
* **deps:** update plugin npm-publish to v4.1.9 ([#1009](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1009)) ([660a405](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/660a405cc9ae645f70ae4562cfb94406f07e1036))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.1.6 ([#997](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/997)) ([f1854b0](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/f1854b0603173c8f2c7af435874b109b446ea635))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.1.7 ([#1004](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1004)) ([9c79525](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/9c795257a000c4c53d1e5f869611b7d8f3234400))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.1.8 ([#1023](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1023)) ([17b31d3](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/17b31d364cfd960b49e47ca9a9fff6c634abc517))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.1.9 ([#1028](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1028)) ([2edd677](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/2edd6772f17773894fb0dd18f64dbf1f024792d5))
* **deps:** update plugin publishoncentral to v9.1.10 ([#1007](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1007)) ([05a3ea4](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/05a3ea4db73d6f79787122c41082dc339e77d42e))
* **deps:** update plugin publishoncentral to v9.1.11 ([#1012](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1012)) ([2290572](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/229057246947c059ee8252f88cfd76569a56a3d2))
* **deps:** update plugin publishoncentral to v9.1.12 ([#1024](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1024)) ([93e44bb](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/93e44bbeef909af16ab50aa9a2e203187ce3d11d))
* **deps:** update plugin publishoncentral to v9.1.9 ([#998](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/998)) ([3e2a90d](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/3e2a90de08ef028b5bf01b8858c3c1e260358006))

### Build and continuous integration

* **deps:** update actions/checkout action to v6.0.2 ([#1014](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1014)) ([90a84d4](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/90a84d4e427c3005da3b4b138793a08029cd219c))
* **deps:** update actions/setup-node action to v6.2.0 ([#1002](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1002)) ([9e5520f](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/9e5520fabb14368772a408b1c83af1d7b18ab9db))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.18 ([#1000](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1000)) ([e105e06](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e105e06a30b3af8984f8e860c6020dfd2c5c6db5))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.19 ([#1010](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1010)) ([e12af49](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e12af4964c1b969f7e93ed134c35f264967d59ec))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.20 ([#1013](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1013)) ([6e00a02](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/6e00a029617c0259f325c02110a5f3c97f8d0286))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.21 ([#1017](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1017)) ([12278ad](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/12278ad0b4ca8c1914f1daf8b52edca4fdd40fab))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.22 ([#1018](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1018)) ([dec24cc](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/dec24cce09a27f7c693de1123847caf17990be0c))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.23 ([#1026](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/1026)) ([31f4e4a](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/31f4e4a440c0085ecbb3deaef4d16a4245b1cbd3))

## [0.3.6](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/compare/0.3.5...0.3.6) (2025-12-16)

### Dependency updates

* **core-deps:** update dependency org.jetbrains.kotlin.multiplatform to v2.3.0 ([#996](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/996)) ([2828d71](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/2828d71d4fa255f7bbee77b789b40e6b0d98aef6))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.150 ([#955](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/955)) ([b32a6c5](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/b32a6c5eaeaf02739b6f788903795e3acc732add))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.151 ([#956](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/956)) ([1095f9c](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/1095f9c40d261c2ddebf6b2d0797fbd458bc9f5a))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.152 ([#957](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/957)) ([0c2059f](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/0c2059f75be12fb2f900be4fa767a9306481dc64))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.153 ([#969](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/969)) ([b087589](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/b087589629a6d0329f8e47fa7d210d9b5264e5a8))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.154 ([#971](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/971)) ([465674c](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/465674cd0f82ceb1e2f3fe0214667b3949a92062))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.155 ([#972](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/972)) ([7742730](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/774273097e3d15bebe9b5f000f360c9e2510ad4e))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.156 ([#975](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/975)) ([ff32417](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/ff3241732542cf80c42afba7d5f604b6aa1a6cb4))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.157 ([#985](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/985)) ([624d9d4](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/624d9d480cbb90cf9030d564e1f28d103dd7aad5))
* **deps:** update gradle to v9.2.0 ([#962](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/962)) ([90d2b5c](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/90d2b5cd20b8d3138eda0d1841ee91cb4537b82e))
* **deps:** update gradle to v9.2.1 ([#977](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/977)) ([904194b](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/904194bf51ba559d226ecbb0892bc779aa013bfe))
* **deps:** update node.js to v22.21.1 ([#965](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/965)) ([dc5855c](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/dc5855ce37394ddc193881f715112df231447a76))
* **deps:** update node.js to v24 ([#966](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/966)) ([1df9bf9](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/1df9bf90861cf518d55bea8cdb9556faa84d21b5))
* **deps:** update node.js to v24.11.1 ([#973](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/973)) ([8181ed9](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/8181ed95fa96d0226c679bb50bb5f4645b3ecf00))
* **deps:** update node.js to v24.12.0 ([#994](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/994)) ([912fa83](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/912fa83cd315ec7d60032f5e9bc975c94429ae2a))
* **deps:** update plugin com.gradle.develocity to v4.3 ([#991](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/991)) ([fe0e02f](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/fe0e02f04198985c9d13f9c3aeb3d5bd872e61fb))
* **deps:** update plugin gitsemver to v7.0.5 ([#949](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/949)) ([b67f8de](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/b67f8dec4de68ad8ea412496de977844e0a9ca31))
* **deps:** update plugin gitsemver to v7.0.6 ([#958](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/958)) ([7540672](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/75406726efcc51062440e92c9eaae7ecb15b30ae))
* **deps:** update plugin gitsemver to v7.0.7 ([#983](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/983)) ([e296f22](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e296f223435e720c2fee528324255bf6de5d1bd2))
* **deps:** update plugin gitsemver to v7.0.8 ([#995](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/995)) ([39c6650](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/39c6650e7fe73b9cc0c71549d776595dd5640d16))
* **deps:** update plugin kotlin-qa to v0.95.2 ([#953](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/953)) ([05dddaf](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/05dddaf9f100b45f4175e27a7dc23a630080368c))
* **deps:** update plugin kotlin-qa to v0.95.3 ([#963](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/963)) ([2d323ec](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/2d323ecc5c633168f4204704f99c0facd33da264))
* **deps:** update plugin kotlin-qa to v0.96.0 ([#967](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/967)) ([11fffb3](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/11fffb34bdc80f487939ac4cbbb8db33fada2097))
* **deps:** update plugin kotlin-qa to v0.97.0 ([#974](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/974)) ([e35538a](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e35538a9fd65cf7de91919fa2aa3e01f2cc49656))
* **deps:** update plugin kotlin-qa to v0.98.0 ([#976](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/976)) ([876421b](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/876421b1e1627c1d717c2f9a5a58f2203abe4790))
* **deps:** update plugin kotlin-qa to v0.98.2 ([#978](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/978)) ([41219e9](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/41219e93d113746bec2b27f7b7143f24d4cb8e3c))
* **deps:** update plugin kotlin-qa to v0.99.0 ([#986](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/986)) ([5d4b585](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/5d4b5858d807634d07e8b275a529c89ba9e881fb))
* **deps:** update plugin multijvmtesting to v4.3.1 ([#954](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/954)) ([4f64e91](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/4f64e91c8fb8800e267606f2342286f722bb2bf7))
* **deps:** update plugin multijvmtesting to v4.3.2 ([#959](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/959)) ([6413a90](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/6413a90b52937e708b10e5af9775b75d8c0696a5))
* **deps:** update plugin npm-publish to v4.1.4 ([#950](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/950)) ([73a4c66](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/73a4c66dae8293da89ba4ab9dacde8d4d1acf338))
* **deps:** update plugin npm-publish to v4.1.5 ([#960](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/960)) ([9671596](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/9671596b97a80e9a8a13b04c856541c70f49ced5))
* **deps:** update plugin npm-publish to v4.1.8 ([#979](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/979)) ([95c97e2](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/95c97e2afa2b35ad8061293782967b2ce14c3d50))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.1.3 ([#951](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/951)) ([2af3154](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/2af3154b935ffc5940e32c10f5b54dbc10334cef))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.1.4 ([#964](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/964)) ([684c067](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/684c067aba9fd238417abed4ae3c5055d685f51d))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.1.5 ([#980](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/980)) ([dbbd0c3](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/dbbd0c3d8763d3af1c33adcaa74ac5b17974330c))
* **deps:** update plugin publishoncentral to v9.1.6 ([#952](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/952)) ([ddafca4](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/ddafca4978cfb4e83246df58a07933903b3c6849))
* **deps:** update plugin publishoncentral to v9.1.7 ([#961](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/961)) ([59826c8](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/59826c82f74412a5cefa64c9efab6d050de8cf00))
* **deps:** update plugin publishoncentral to v9.1.8 ([#981](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/981)) ([0572a89](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/0572a8970ff40f2b906aadba71406be1b6e26d61))

### Build and continuous integration

* **deps:** update actions/checkout action to v5.0.1 ([#982](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/982)) ([601c274](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/601c27482915da26d17e586168fb6a230a856f9d))
* **deps:** update actions/checkout action to v6 ([#984](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/984)) ([75960f0](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/75960f0d433e0c63fe60588cc6c51c120086c806))
* **deps:** update actions/checkout action to v6.0.1 ([#987](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/987)) ([19e9a95](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/19e9a950af7e887c8a6bff0b7adab85a56c70e35))
* **deps:** update actions/setup-node action to v6.1.0 ([#988](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/988)) ([a0c39f9](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/a0c39f9f7887d2299b17181aa33df0994064da8f))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.11 ([#968](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/968)) ([51e961b](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/51e961bdf68d941e7632c5a6ae17118d5965f24f))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.12 ([#970](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/970)) ([0446412](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/0446412fba96d38d3f8be0d6df429f4c7b1b032d))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.13 ([#989](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/989)) ([89484e4](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/89484e4fb3011e0355e82edb54e60d7f71336f4b))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.14 ([#990](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/990)) ([2e416c8](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/2e416c8942cf389d083a4c59e15dcef90f75caad))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.15 ([#992](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/992)) ([fdb0f97](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/fdb0f97e8186e2148c5aa5c1ae21bffab508d282))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.17 ([#993](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/993)) ([4dd9ae5](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/4dd9ae556c063285798c83d48a815e41989d13df))

## [0.3.5](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/compare/0.3.4...0.3.5) (2025-10-23)

### Dependency updates

* **core-deps:** update dependency org.jetbrains.kotlin.multiplatform to v2.2.21 ([#948](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/948)) ([d43008f](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/d43008f544ea1ad91e4250d4c8917657d25513af))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.148 ([#945](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/945)) ([9188eb4](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/9188eb49985fc48fd09554dd7dbe44bb8da63d25))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.149 ([#946](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/946)) ([2568842](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/2568842602fbf6a729ddf117762ce76e64588298))
* **deps:** update node.js to v22.21.0 ([#947](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/947)) ([eebe427](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/eebe42768f5d65a91c55e555072b9e88a52c281c))

## [0.3.4](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/compare/0.3.3...0.3.4) (2025-10-15)

### Dependency updates

* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.142 ([#919](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/919)) ([1a5e4ca](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/1a5e4ca989f3ccac929eafa2214cfb76b17190e1))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.143 ([#920](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/920)) ([5e1cb2f](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/5e1cb2f9cc0d2494b63de1c3325ce5378891bfec))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.144 ([#923](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/923)) ([9120887](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/912088718d670a311e835d94d1881034f8cfd0a4))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.145 ([#924](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/924)) ([de956dc](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/de956dc8943096d8d7b00de2d4f17ccedddf450d))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.146 ([#936](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/936)) ([4c252aa](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/4c252aa6258323819bb8b4b83c2f0cc1d025489c))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.147 ([#939](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/939)) ([52f5019](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/52f5019bfe44498fa3c3d0f194ec288abc3af785))
* **deps:** update gradle to v9.1.0 ([#925](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/925)) ([46cb3b5](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/46cb3b529f6e960e46f2e6cc8cd4636dd54f173e))
* **deps:** update node.js to v22.20.0 ([#937](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/937)) ([6ea5662](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/6ea5662aa336e18f0ef9275cf146ed8d5bab822f))
* **deps:** update plugin com.gradle.develocity to v4.2 ([#922](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/922)) ([af377fd](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/af377fda2d39ec1c37779e69a7514b1945197f18))
* **deps:** update plugin com.gradle.develocity to v4.2.1 ([#941](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/941)) ([aa8f545](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/aa8f5451ca749e88d1bb20c1dfa1cc547cb2ad97))
* **deps:** update plugin com.gradle.develocity to v4.2.2 ([#942](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/942)) ([adff829](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/adff8298e4b9fb1abe6630e605f5a107d7e670fe))
* **deps:** update plugin gitsemver to v7.0.3 ([#915](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/915)) ([bed14c0](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/bed14c0d982e8fac532bf5377dc773cd6bcf77a8))
* **deps:** update plugin gitsemver to v7.0.4 ([#926](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/926)) ([4bcdf58](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/4bcdf58b80c7b2e62366d9042bf5f08d4ddf9cf5))
* **deps:** update plugin kotlin-qa to v0.94.1 ([#916](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/916)) ([9795703](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/9795703098add4f7d115c58f6c7fa5ea339e962d))
* **deps:** update plugin kotlin-qa to v0.95.0 ([#921](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/921)) ([1ba6dee](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/1ba6dee97b8c87adad50d397d48071ec3e50854f))
* **deps:** update plugin kotlin-qa to v0.95.1 ([#930](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/930)) ([e51c7bd](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e51c7bd8709b16de5c2763710b81cf48918a1fea))
* **deps:** update plugin multijvmtesting to v4.1.1 ([#917](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/917)) ([5598512](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/55985123ae56a13a147b385fe9d79b630e987671))
* **deps:** update plugin multijvmtesting to v4.1.2 ([#931](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/931)) ([56c6ab0](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/56c6ab0da6cd5416641871a4164b7316ab542ab7))
* **deps:** update plugin multijvmtesting to v4.2.0 ([#932](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/932)) ([1f0141a](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/1f0141ac2eb2fc03fa3fbf1850c6dbe1be921a6a))
* **deps:** update plugin npm-publish to v4.1.3 ([#928](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/928)) ([c3b20f1](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/c3b20f16c70047eee90c943ae5e2778e693857a8))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.1.1 ([#918](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/918)) ([b2dfdec](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/b2dfdecd3c010eafb2565286327c6f59cf46a538))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.1.2 ([#929](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/929)) ([872d0f0](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/872d0f09cab5a7fc415acdd1b69edf86c98d307b))
* **deps:** update plugin publishoncentral to v9.1.4 ([#914](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/914)) ([3543a9a](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/3543a9af60909e0dae743f513ffb8fa578f72280))
* **deps:** update plugin publishoncentral to v9.1.5 ([#927](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/927)) ([6db5831](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/6db58311849c1136368931e087624a32414e9ad2))

### Documentation

* **deps:** update plugin dokka to v2.1.0 ([#944](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/944)) ([db7a97a](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/db7a97ae4aa35e1108cae7f0dc0a0ffb9c342d1f))

### Build and continuous integration

* **deps:** update actions/setup-node action to v6 ([#943](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/943)) ([b01be13](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/b01be13aab68df51d5a5e2d642e356e0f5610ed8))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.10 ([#940](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/940)) ([dbd0198](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/dbd01982995d300218c3d80069acbfc751a2a9d0))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.8 ([#933](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/933)) ([1d49621](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/1d4962177cf84e8c0a38f44ed6be213296a77824))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.9 ([#938](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/938)) ([6c7b49a](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/6c7b49ac52697359f887de7dc4ca1e27ed60b7b4))
* **deps:** update dependency macos github actions runner to v15 ([#934](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/934)) ([17b3f6b](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/17b3f6ba01d2dbbbc4e96b1c13bb2a2e26ce0283))
* **deps:** update dependency macos to v15 ([#935](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/935)) ([66f8a5b](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/66f8a5b6ff71675df9d67bf3769108b467ee498d))

## [0.3.3](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/compare/0.3.2...0.3.3) (2025-09-10)

### Dependency updates

* **core-deps:** update dependency org.jetbrains.kotlin.multiplatform to v2.2.20 ([#912](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/912)) ([6f07e05](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/6f07e054059d529fbb0978f05c355fbf3e1780ca))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.140 ([#898](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/898)) ([5496ce2](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/5496ce2ced1d6b5c839a1a8294f5da69a83ceb30))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.141 ([#908](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/908)) ([48a8859](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/48a88598cbd8c974f76bd901307e8a8c7a07a2ca))
* **deps:** update node.js to v22.19.0 ([#906](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/906)) ([3082154](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/308215421cb85b2407e621dd909b205593f1785a))
* **deps:** update plugin com.gradle.develocity to v4.1.1 ([#899](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/899)) ([1b7ec4d](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/1b7ec4da660c70839a1705dc4accd3b281eae098))
* **deps:** update plugin gitsemver to v6.0.1 ([#890](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/890)) ([8e26349](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/8e26349a0c5b8bd59cec105ad3700367265084bf))
* **deps:** update plugin gitsemver to v6.0.2 ([#900](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/900)) ([0982af6](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/0982af651107963cef238eea38fc49877233de8a))
* **deps:** update plugin gitsemver to v7 ([#901](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/901)) ([a144bc3](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/a144bc36440803d0322154cafb9041c39399f3f5))
* **deps:** update plugin gitsemver to v7.0.2 ([#903](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/903)) ([f860e34](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/f860e3430ea68a34c82bbd3627c13817fd36d8c7))
* **deps:** update plugin kotlin-qa to v0.93.2 ([#895](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/895)) ([a47211d](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/a47211dd1b473bc3f27a52bebf02652cad91fd8d))
* **deps:** update plugin kotlin-qa to v0.93.3 ([#897](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/897)) ([f80a9bb](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/f80a9bbe2fffa22a01370ef8e5a42bba763a37fe))
* **deps:** update plugin kotlin-qa to v0.94.0 ([#905](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/905)) ([fd2f6e7](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/fd2f6e7bbc270cf1931929ba4a503242a2581b88))
* **deps:** update plugin multijvmtesting to v4.0.3 ([#891](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/891)) ([635731b](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/635731b3af61cfb972b3de9c5a697d7854443896))
* **deps:** update plugin multijvmtesting to v4.1.0 ([#894](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/894)) ([aec0b71](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/aec0b7125723e69e1b24afe14daecb6cea0f3815))
* **deps:** update plugin npm-publish to v4.1.1 ([#892](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/892)) ([610e1e4](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/610e1e4a41be718c9ccd3f519a76d0d0543e0ff2))
* **deps:** update plugin npm-publish to v4.1.2 ([#913](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/913)) ([3e4ebee](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/3e4ebee8d74437079b0c05dbd0363869420343e9))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.0.30 ([#896](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/896)) ([7416d6a](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/7416d6afa39a57a361777f9c9d50fc5e5d490cf0))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.1.0 ([#907](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/907)) ([61bae97](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/61bae97e14e64ede67ed2645b392a6e0e771b385))
* **deps:** update plugin publishoncentral to v9.1.3 ([#893](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/893)) ([ee7dafc](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/ee7dafc6697e7995bc4a55880d47a9c9a4bf7357))

### Build and continuous integration

* **deps:** update actions/setup-node action to v5 ([#909](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/909)) ([fe31f76](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/fe31f766278ca01bcc73e4de2d7937c2bd99179b))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.4 ([#902](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/902)) ([a668f0b](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/a668f0b766925cdac3bc9f7b921129ad2866e72c))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.5 ([#904](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/904)) ([d162fc8](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/d162fc8b50c588cceba5b70596c5e047a44817b9))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.6 ([#910](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/910)) ([205ea98](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/205ea98cd09039346512a0ff80b0edda33c82357))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.7 ([#911](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/911)) ([42fc202](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/42fc2025e5022f1df087c532aaa66a4ec0081926))

## [0.3.2](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/compare/0.3.1...0.3.2) (2025-08-14)

### Dependency updates

* **core-deps:** update dependency org.jetbrains.kotlin.multiplatform to v2.2.10 ([#887](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/887)) ([7252e13](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/7252e13ece25f663ff4b1ca201ce0d1b75f46624))
* **deps:** update plugin kotlin-qa to v0.93.1 ([#888](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/888)) ([a7ecfde](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/a7ecfde350b681b205b7b5142a5f20e13e3de84a))
* **deps:** update plugin multijvmtesting to v4 ([#875](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/875)) ([bbb3b99](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/bbb3b990f72244e9b7cc4578bb81584ea029fec6))
* **deps:** update plugin npm-publish to v4.1.0 ([#886](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/886)) ([219b2d1](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/219b2d11580b80f3c9b85d77e595c18372cfc357))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.0.29 ([#889](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/889)) ([0db1003](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/0db10031747ca62fb1b862e72cf3ca6680a4ae96))

## [0.3.1](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/compare/0.3.0...0.3.1) (2025-08-14)

### Bug Fixes

* produce java-8 compatible binaries by default ([#881](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/881)) ([b211b1c](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/b211b1ca1ddd6cf14b4841771725fc4edd1782ec))

### Build and continuous integration

* disable the workaround for kotest/kotest[#4521](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/4521) ([#885](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/885)) ([b7733b7](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/b7733b7a7beff9ce9bd39a5adb235db3d6068448))

## [0.3.0](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/compare/0.2.11...0.3.0) (2025-08-14)

### Features

* enable wasmWasi ([#884](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/884)) ([ebfa86a](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/ebfa86a690f72b00975c77e2609737a5dd48ddde))

### Dependency updates

* **deps:** update dependency gradle to v9 ([#869](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/869)) ([4c46924](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/4c469241c8e750bb2b2a5db844285c1d4f5c2314))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.137 ([#862](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/862)) ([bd4ea06](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/bd4ea0602e7644404f8386a498a72413c6e74895))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.138 ([#865](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/865)) ([e09b6db](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e09b6dbe5657ff1be8c8c91cfb69316d8809fec1))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.139 ([#872](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/872)) ([f15dfed](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/f15dfed403f249baf14553aa648bedaaee97b272))
* **deps:** update node.js to v22.17.1 ([#863](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/863)) ([af93fcb](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/af93fcb6fb0073bf1525f3a4bb69df42c33a06a1))
* **deps:** update node.js to v22.18.0 ([#870](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/870)) ([68fc5ac](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/68fc5acf30cfc4bf2d56a2738728f45f3e84dcd0))
* **deps:** update plugin com.gradle.develocity to v4.1 ([#861](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/861)) ([e55c094](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e55c0948cb9fbb5c5b1ce59ae032673925cba0db))
* **deps:** update plugin gitsemver to v6 ([#879](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/879)) ([8a2a3b6](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/8a2a3b6d96103c5bb8834c2ac9f51840caf04627))
* **deps:** update plugin kotlin-qa to v0.92.0 ([#866](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/866)) ([186917d](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/186917d92e400e7321f72f533299db7f6391aaa8))
* **deps:** update plugin kotlin-qa to v0.93.0 ([#867](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/867)) ([f9aac4d](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/f9aac4d8634cd4a03e55f45c6299f857bb89ccd9))
* **deps:** update plugin multijvmtesting to v3.6.0 ([#864](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/864)) ([67834dd](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/67834ddd1f1609c9748f7455f79cf8d6ab648350))
* **deps:** update plugin multijvmtesting to v3.6.1 ([#874](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/874)) ([758c80c](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/758c80cf5a249f3942ef8284f0d8d940f027cec7))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.0.28 ([#859](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/859)) ([a09a283](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/a09a28394f4c94706a8fb116a3def12f977dd07d))
* **deps:** update plugin publishoncentral to v9.0.8 ([#860](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/860)) ([11c9b8e](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/11c9b8ed8666cd215cb1c9625857cfb16765dc70))
* **deps:** update plugin publishoncentral to v9.1.0 ([#868](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/868)) ([19689e5](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/19689e5d2dfca26ad25ec38973821cd36b5c38c6))
* **deps:** update plugin publishoncentral to v9.1.2 ([#880](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/880)) ([771ffcf](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/771ffcfb5d09bfa814c7900c2ccabe38ba4a7bac))

### Build and continuous integration

* add dispatched workflow permissions ([af7d7be](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/af7d7be10cc061faf336fbd930f37aa73749fe04))
* add permission management ([e2cbbfc](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e2cbbfc472dd4227e2f70dad12b5b0975a9637c0))
* **deps:** update actions/checkout action to v5 ([#877](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/877)) ([1066a58](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/1066a58635a11666bebeeb9e82da86d488510c70))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.2 ([#871](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/871)) ([9e0b2c2](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/9e0b2c21dc9fdbbb2b5d6377bda81008e2c7b9bd))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.3 ([#873](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/873)) ([d1914b3](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/d1914b3d3528b5f3c04f42709a5cdb9c6463ddbf))
* improve branch name detection in the dispatcher workflow ([71e294b](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/71e294baaf122b2953c8c9e51dc17834a58b1e0c))
* **release:** enable beta releases for selected branches ([#858](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/858)) ([becab90](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/becab907ced84c0d9104debadc20352e4d6136cd))
* remove unused step id ([ab22cdc](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/ab22cdcc4a7ff2101af73c625ed52a12f905ef45))
* run in parallel by default ([#882](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/882)) ([35b872e](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/35b872ed8994ca8a6c2d792e392bc0a7dff81a96))

### Style improvements

* switch to `ktlint_code_style=intellij_idea` ([5f96804](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/5f968044f0e24f81d58d77983a175dcaccff82a5))

## [0.2.11](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/compare/0.2.10...0.2.11) (2025-07-10)

### Dependency updates

* **deps:** update dependency gradle to v8.14.3 ([5dd8db3](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/5dd8db3eb13fe44e1a554cee953f3ce7f303abab))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.134 ([#838](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/838)) ([0ee827c](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/0ee827c069f1254baa541f0c994ae99d98846242))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.136 ([a00ee14](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/a00ee14a0a24152231594115f224447650def007))
* **deps:** update node.js to v22.17.0 ([#834](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/834)) ([d5cb344](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/d5cb344b5b7445117de3577b495c548b08fb9f53))
* **deps:** update plugin gitsemver to v5.1.5 ([#836](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/836)) ([7bfe546](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/7bfe546710dcf8d5fe1cc61ef3eeda27606f21ff))
* **deps:** update plugin gitsemver to v5.1.7 ([3740a3c](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/3740a3c18a7dec3f087352df394bc38d9a967606))
* **deps:** update plugin kotlin-qa to v0.89.2 ([#831](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/831)) ([1e248cf](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/1e248cf8995742419a699c8f2c578b14fdf82092))
* **deps:** update plugin kotlin-qa to v0.90.0 ([#835](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/835)) ([34eefa8](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/34eefa8bf5113fd184b7f8a8da2c4cb2ce84810f))
* **deps:** update plugin kotlin-qa to v0.90.1 ([#837](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/837)) ([a4a7a99](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/a4a7a9947b61f63a38220a797a5e4fdd16be9efb))
* **deps:** update plugin multijvmtesting to v3.5.2 ([#832](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/832)) ([dc5f78a](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/dc5f78a7e4a38cb2bb6c29b7cd24e49f51a65a1e))
* **deps:** update plugin multijvmtesting to v3.5.4 ([cd31525](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/cd31525e2aedc72749a9ad4d633904956dd0b257))
* **deps:** update plugin npm-publish to v4.0.7 ([3f2c349](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/3f2c349f999bce92764689c082956f7e585b0967))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.0.27 ([#833](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/833)) ([1cffecc](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/1cffecc944431a4a7769d6d4dda78b38661e0c30))

### Bug Fixes

* **release:** migrate to Maven Central Portal ([4b1741f](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/4b1741f34169ce5b01afc36d0778317aa8c570cf))

### Build and continuous integration

* disable releases on non-stable versions ([66ccd78](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/66ccd786bfe3027a5511664e9475724542944b9c))
* simplify the pipeline structure ([31072e1](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/31072e17b21860306ab5f9ce6ddcdeadfd045566))

### General maintenance

* ignore node modules ([57fd752](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/57fd752137d2c4905946643a12221c38fda7f8cb))

## [0.2.10](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/compare/0.2.9...0.2.10) (2025-06-23)

### Dependency updates

* **core-deps:** update dependency org.jetbrains.kotlin.multiplatform to v2.2.0 ([#830](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/830)) ([e54048e](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e54048ec0a28038b19897d37eddcd61ae539eaa7))
* **deps:** update dependency gradle to v8.14.1 ([#806](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/806)) ([0143235](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/0143235119b81deb28ae0f896b5c37bf4cbcb712))
* **deps:** update dependency gradle to v8.14.2 ([#821](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/821)) ([6f67aa4](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/6f67aa4366c3ff0ed5dd9637484feb8faa2d89d5))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.128 ([#800](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/800)) ([f58b076](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/f58b07684af33b8cbeab0814f9db2b54fabc652b))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.129 ([#811](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/811)) ([8320330](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/83203307b0e7fbac6c2b40e2b59f4869c3d9ca5f))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.130 ([#814](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/814)) ([9522a3d](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/9522a3d3b3b127fe9b550e6bf27da8e498e7c713))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.131 ([#815](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/815)) ([52c0f66](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/52c0f66612dcd7952be4c9e54dc68742b430247f))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.132 ([#818](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/818)) ([acc048d](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/acc048d47229a1af3f7bf6d786d6c89d248a009b))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.133 ([#820](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/820)) ([7ce820f](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/7ce820f6472ea7757c584f91d553afd0e69b921b))
* **deps:** update node.js to v22.15.1 ([#803](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/803)) ([d058b0f](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/d058b0f92d45bf0c12df5d45e5a53faed72bc4a1))
* **deps:** update node.js to v22.16.0 ([#812](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/812)) ([e9cac75](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e9cac75f0127e9c6d1c5bf3b1f16c603d3a58fc2))
* **deps:** update plugin com.gradle.develocity to v4.0.2 ([#816](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/816)) ([c20125d](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/c20125d7d980e4ad743235c6b3443b40d9213e80))
* **deps:** update plugin gitsemver to v5.1.3 ([#795](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/795)) ([57798c2](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/57798c2c39ee4889d72d090ee723c3e5808d4adc))
* **deps:** update plugin gitsemver to v5.1.4 ([#822](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/822)) ([4b530bd](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/4b530bd57992eb5019f7a36d598ca1960a4b8499))
* **deps:** update plugin kotlin-qa to v0.86.2 ([#796](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/796)) ([0c30c10](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/0c30c10e992a4f6accb536a477e6df15272d31a9))
* **deps:** update plugin kotlin-qa to v0.87.0 ([#805](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/805)) ([c95100f](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/c95100fd2b6f2d6bf0cdef7ef65a0db2470f072d))
* **deps:** update plugin kotlin-qa to v0.87.1 ([#807](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/807)) ([851051c](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/851051ccb9073957f5022bcbd289298c386a2f83))
* **deps:** update plugin kotlin-qa to v0.88.0 ([#813](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/813)) ([d349bdd](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/d349bdd6115c855714f5dbf6b786855678254c26))
* **deps:** update plugin kotlin-qa to v0.89.0 ([#819](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/819)) ([ba295fd](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/ba295fd02956736572ea7b4638225089c6c1817a))
* **deps:** update plugin kotlin-qa to v0.89.1 ([#825](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/825)) ([5064bfb](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/5064bfb4abca3b9ff7062b29fa533c86aa414cb4))
* **deps:** update plugin multijvmtesting to v3.4.2 ([#797](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/797)) ([27c8007](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/27c8007f93252b6991e6924cd8f4744440ca8367))
* **deps:** update plugin multijvmtesting to v3.4.3 ([#808](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/808)) ([1b8a116](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/1b8a116312c4082d2422041a5fbfa629b583db78))
* **deps:** update plugin multijvmtesting to v3.5.0 ([#817](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/817)) ([7375d9d](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/7375d9dbea7b8caffddc6bb0369c9ca9f707c3cb))
* **deps:** update plugin multijvmtesting to v3.5.1 ([#823](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/823)) ([0643316](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/0643316f7d7e5d3aa7a7942a8c2b9d5dd640fe0a))
* **deps:** update plugin npm-publish to v4.0.3 ([#799](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/799)) ([9d8a6ec](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/9d8a6ece5a58f7909706399af932a8741f645872))
* **deps:** update plugin npm-publish to v4.0.4 ([#810](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/810)) ([38c03c1](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/38c03c1f3543aef7c1bab44f58d30f5e70ba2921))
* **deps:** update plugin npm-publish to v4.0.5 ([#824](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/824)) ([e91eb4a](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e91eb4ac965a241b802eb212a9b1b5b74be2ab61))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.0.24 ([#798](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/798)) ([539ea3f](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/539ea3f6a8be747990d954493f5237de1fd43fea))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.0.25 ([#809](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/809)) ([de92d18](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/de92d1878c497eec00c595494d58a301c2b6d48f))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.0.26 ([#826](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/826)) ([35ea3a1](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/35ea3a1c08d39938d19dbb8287f7158f520686fd))
* **deps:** update plugin org.gradle.toolchains.foojay-resolver-convention to v1 ([#804](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/804)) ([2d854dc](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/2d854dc86ebe1bd183ce31b65c5e434f8a02537d))

### Build and continuous integration

* **deps:** update danysk/build-check-deploy-gradle-action action to v3.7.19 ([#801](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/801)) ([e750ad1](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e750ad17e68932473dc864e847a82ddb8e9c778d))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.7.20 ([#802](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/802)) ([efaaf11](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/efaaf110b0a5097932462847d0fdf73033e24e8a))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4 ([#828](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/828)) ([6cdbc26](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/6cdbc26c14e400d6f1bf5df36f4b91b2b859ca63))
* **deps:** update danysk/build-check-deploy-gradle-action action to v4.0.1 ([#829](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/829)) ([75994c9](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/75994c9421908c9b36132bd29d5d301a9f5ab9bb))
* simplify the testing and drop kotest ([9fba40e](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/9fba40e25deda8d483d382bac36beebea35212ec))

### Style improvements

* fix ktlint issues ([c0dce1d](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/c0dce1d0a6e79398dc08e1d8c705c922e7d80ceb))

## [0.2.9](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/compare/0.2.8...0.2.9) (2025-05-13)

### Dependency updates

* **core-deps:** update kotlin monorepo to v2.1.21 ([#794](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/794)) ([af03e52](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/af03e52cbeef1c1803f7a920d10aa2cd0a8d7b64))
* **deps:** update dependency gradle to v8.14 ([#785](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/785)) ([88c4aba](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/88c4abab84e807599667fb8ae0ed89f0e6e5423e))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.126 ([#789](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/789)) ([0d7629d](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/0d7629d57ec5dbe31896c797701726944d25d408))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.127 ([#790](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/790)) ([c72db02](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/c72db02ff5b509da4e1f2d931212a173fb336ebf))
* **deps:** update node.js to v22.15.0 ([#781](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/781)) ([2402a74](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/2402a741e44616fcbcc67ff563adebc1a0518836))
* **deps:** update plugin com.gradle.develocity to v4 ([#772](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/772)) ([2824455](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/282445516671cf53572182554f335a61de4c3b1e))
* **deps:** update plugin com.gradle.develocity to v4.0.1 ([#782](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/782)) ([55cc99b](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/55cc99be55680cfb66a85ea8788c781037351448))
* **deps:** update plugin gitsemver to v5 ([#778](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/778)) ([22ae427](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/22ae427ed081f9c41a91082ed213aef5b7f5bc87))
* **deps:** update plugin gitsemver to v5.1.2 ([#783](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/783)) ([6c19c6f](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/6c19c6f8b8d852f1997b0d6e12ed7f0835651e9a))
* **deps:** update plugin kotlin-qa to v0.84.1 ([#767](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/767)) ([db3d312](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/db3d3120d4032dc2db128784a6405c3e49b8bf6f))
* **deps:** update plugin kotlin-qa to v0.85.0 ([#769](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/769)) ([fb772f6](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/fb772f654bad9ebee0bea74c8edeac5b7d6f0bf7))
* **deps:** update plugin kotlin-qa to v0.86.1 ([#786](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/786)) ([f81add1](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/f81add1c3b0843ca81d98c65a98bd46184acb662))
* **deps:** update plugin multijvmtesting to v3.3.0 ([#761](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/761)) ([6b7a73b](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/6b7a73bab3cd9171d6adc678a6c25f5852762de1))
* **deps:** update plugin multijvmtesting to v3.4.0 ([#780](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/780)) ([28ee080](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/28ee08036cebd3aca2136d25951ec53534efd1ea))
* **deps:** update plugin multijvmtesting to v3.4.1 ([#784](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/784)) ([bd01b3c](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/bd01b3cfc2b53eae7a42bec0d0e7bf7051b6831e))
* **deps:** update plugin npm-publish to v4.0.2 ([#787](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/787)) ([db9c7f8](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/db9c7f8bd9134e20c8d8fc9ffe6bccfb1035bcb5))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.0.23 ([#788](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/788)) ([db38402](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/db3840298474f0749e8964446886c354df194086))
* **deps:** update plugin org.gradle.toolchains.foojay-resolver-convention to v0.10.0 ([#776](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/776)) ([16741c0](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/16741c0ab093b0b8cfc14c2dc68cf00a276a0c4e))
* **deps:** update plugin publishoncentral to v8.0.5 ([#759](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/759)) ([00aafb4](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/00aafb48c6ddc50e6d3ec4a9ed2081c0f672114f))
* **deps:** update plugin publishoncentral to v8.0.6 ([#771](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/771)) ([52b0e59](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/52b0e59de1803b6c5c1a6d7566516afaf4f6e845))
* **deps:** update plugin publishoncentral to v8.0.7 ([#791](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/791)) ([9c97d3a](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/9c97d3a4e77ed8de8feec252a497426b220e67b2))

### Build and continuous integration

* **deps:** update actions/setup-node action to v4.4.0 ([#777](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/777)) ([7dc3b10](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/7dc3b10a765e503140c278386cb489e94ca16926))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.7.15 ([#773](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/773)) ([c3e661c](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/c3e661cedc55cfe6e1652f6db835db4e9506c6ff))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.7.16 ([#775](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/775)) ([9ff34dd](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/9ff34dd02b41944677a6b8b12c0f73ea515df149))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.7.17 ([#779](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/779)) ([6c0332f](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/6c0332fa08b278114efda91802e0eed6219406d1))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.7.18 ([#792](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/792)) ([f88bc4f](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/f88bc4f57ce1a91bd3add2a35e441e9b19aa0391))
* **deps:** update dependency windows github actions runner to v2025 ([#774](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/774)) ([5f1d5bb](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/5f1d5bb0a117542a47b9119ccab31cb3a07bd38f))

## [0.2.8](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/compare/0.2.7...0.2.8) (2025-03-31)

### Dependency updates

* **core-deps:** update kotlin monorepo to v2.1.20 ([#757](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/757)) ([746041c](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/746041c416f5f3ed5d9e667cdb2a72ff40311475))
* **deps:** update dependency gradle to v8.13 ([#747](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/747)) ([f9356cb](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/f9356cb0511a3ab867b0c2ac89444cdb7ba61809))
* **deps:** update dependency io.kotest.multiplatform to v6.0.0.m2 ([#735](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/735)) ([28c4774](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/28c47747c84271a6758acf926241efe64f59d294))
* **deps:** update dependency io.kotest.multiplatform to v6.0.0.m3 ([#770](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/770)) ([f0556b6](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/f0556b68368b6a6bf70fb53b7821203012a25924))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.120 ([#736](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/736)) ([999ba39](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/999ba39d9d5c0044c2b70cec47adfef06c0af04b))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.121 ([#737](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/737)) ([fe43e10](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/fe43e109b9278bffb3ee0fda150ed7e4524af7d3))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.122 ([#738](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/738)) ([292baf1](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/292baf106fc6c09194fb5bf4ed2d412b791e07a0))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.123 ([#740](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/740)) ([6fbdb62](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/6fbdb620a85bc69273c88f61cd770c3279456e36))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.124 ([#741](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/741)) ([19c1481](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/19c14815145bf4a6d3b9d12ee1f6eb531dd58fe7))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.125 ([#746](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/746)) ([435184f](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/435184fac92078205e92e6053623f5e41e4c1f4b))
* **deps:** update node.js to v22.14.0 ([#739](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/739)) ([35af0d3](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/35af0d3a5613b1e66e5bad30b015526fd1e2a3b8))
* **deps:** update plugin com.gradle.develocity to v3.19.2 ([#743](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/743)) ([4bf1a9e](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/4bf1a9ed322fe829a2d6005aa3beb30fd329c452))
* **deps:** update plugin gitsemver to v4.0.2 ([#729](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/729)) ([47447fc](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/47447fc11beb67d58f85380a568341b32f023548))
* **deps:** update plugin kotlin-qa to v0.78.3 ([#762](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/762)) ([9492732](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/9492732c89d93368e9e318cf7550fdb1b20d1f76))
* **deps:** update plugin kotlin-qa to v0.79.0 ([#763](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/763)) ([660b50a](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/660b50ae34360e70f44c52c2356c0f6021383b97))
* **deps:** update plugin kotlin-qa to v0.81.1 ([#764](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/764)) ([e39ad1c](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e39ad1cd618adca1186aa796f181812bc738d6e5))
* **deps:** update plugin kotlin-qa to v0.82.0 ([#765](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/765)) ([132adab](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/132adab0831c22e7668a55f35a6234cca70221fe))
* **deps:** update plugin multijvmtesting to v3.2.2 ([#730](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/730)) ([60c1709](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/60c1709a8f6f02c6b377e23d691e7ce1aa93edde))
* **deps:** update plugin multijvmtesting to v3.2.3 ([#748](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/748)) ([f7a1917](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/f7a1917840d207088e1f8f384dc871cde7b649e6))
* **deps:** update plugin multijvmtesting to v3.2.4 ([#758](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/758)) ([e3a5719](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e3a5719a6334f17bafbe9c5c5072a73f20e55244))
* **deps:** update plugin npm-publish to v3.5.3 ([#744](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/744)) ([8af4084](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/8af4084adad4c3ca75e514fcb83fbbace1ee29e3))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.0.20 ([#731](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/731)) ([25706bc](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/25706bc9c75c4c96ef85d237aad012d68e2752a5))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.0.21 ([#749](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/749)) ([9f72aec](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/9f72aec98a0cb5f8d6ed074f8ce3a00273d6045e))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.0.22 ([#760](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/760)) ([adb501b](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/adb501beff142698133c36f77e149c452a7a56e9))
* **deps:** update plugin publishoncentral to v8.0.3 ([#734](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/734)) ([735c6f6](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/735c6f602674b34dbc89c35c207655cb112939a8))
* **deps:** update plugin publishoncentral to v8.0.4 ([#752](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/752)) ([6efe06f](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/6efe06f91a5837e687a6e43c2ff466444db70a0e))
* **deps:** update plugin tasktree to v4.0.1 ([#753](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/753)) ([5a1d4f0](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/5a1d4f0c91823567237bcade3cd997a57286e989))

### Build and continuous integration

* **deps:** switch to my custom npm-publish with fixes for recent Kotlin version ([ba8439a](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/ba8439a351525ffd20dff17eb39e077fa36fd4f5))
* **deps:** update actions/setup-node action to v4.3.0 ([#755](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/755)) ([9c8a407](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/9c8a40796707a3b5d3d3145e8cdaa7a7f2307c65))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.7.10 ([#745](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/745)) ([f7c0e66](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/f7c0e66b5f948412e3fe350d07c1da0a12268223))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.7.11 ([#750](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/750)) ([a368e00](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/a368e009d70835962356b4bd3f72a9825755c404))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.7.12 ([#751](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/751)) ([ca12e86](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/ca12e867ac7844291741affc75209a95054f4b31))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.7.13 ([#756](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/756)) ([451f9db](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/451f9db8c477d20afb0394032fd4e0215b6111a5))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.7.14 ([#768](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/768)) ([55d963b](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/55d963b89e9ff986ee59ce0099fc8514c2f4034f))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.7.7 ([#732](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/732)) ([d8d3a20](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/d8d3a2007c4d40fcd92803ce43d820fce48a613d))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.7.8 ([#733](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/733)) ([66c5e9c](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/66c5e9c4f9081ac84b6c1db59b08e46866d8a101))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.7.9 ([#742](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/742)) ([c59a98e](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/c59a98e04a196a0c200ffce15384dfd988a5fcab))
* use intellij_idea formatting style ([8aa426d](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/8aa426da16ce87f104960fde626303db003334c4))

## [0.2.7](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/compare/0.2.6...0.2.7) (2025-01-27)

### Dependency updates

* **core-deps:** update kotlin monorepo to v2.1.10 ([#726](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/726)) ([31b5589](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/31b558920b4e3ccc389f337abe0c91b8a089c03f))
* **deps:** update dependency gradle to v8.12.1 ([#716](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/716)) ([f61f6d9](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/f61f6d9f1d88fd7e585b71ace64f0bafba05d942))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.118 ([#700](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/700)) ([13224a6](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/13224a6e56f5b2af5413bef6afb3c0aec291f2e3))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.119 ([#710](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/710)) ([615fb3a](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/615fb3aeccb608df5c34c1baa368508042bffbd2))
* **deps:** update node.js to v22.13.0 ([#698](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/698)) ([e22d373](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e22d3735bb5c81e4d37d93d2219f56cf31a1605f))
* **deps:** update node.js to v22.13.1 ([#713](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/713)) ([ac3d2a2](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/ac3d2a25f586d7d2af02344626afd6b78c476533))
* **deps:** update plugin com.gradle.develocity to v3.19.1 ([#712](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/712)) ([25d5d9b](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/25d5d9b935c2b3d84ce0e12e89194325a3340d26))
* **deps:** update plugin gitsemver to v3.1.10 ([#727](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/727)) ([671692b](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/671692b6448b9dc4e3042b880860c021d22c71f0))
* **deps:** update plugin gitsemver to v3.1.8 ([#723](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/723)) ([d6f8e14](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/d6f8e14bcd8387e43197df1e4dc42395e5f4083e))
* **deps:** update plugin gitsemver to v3.1.9 ([#724](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/724)) ([b89b62f](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/b89b62fc83a21fba822b00b48373969b7f7a3436))
* **deps:** update plugin gitsemver to v4 ([#728](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/728)) ([64b22c7](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/64b22c7f939feb80fa8606eb1ca9e241b6d43744))
* **deps:** update plugin multijvmtesting to v3.2.0 ([#715](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/715)) ([feb9c1d](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/feb9c1d50bc15916f2283d9a689f1144b30f0b33))
* **deps:** update plugin multijvmtesting to v3.2.1 ([#717](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/717)) ([cc19546](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/cc19546047d6214c663275b25462a73359d8c12f))
* **deps:** update plugin npm-publish to v3.5.2 ([#709](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/709)) ([0cd3c36](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/0cd3c366b0d88a376e0cf61b6dd64f1200924cc6))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.0.19 ([#718](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/718)) ([fd676f5](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/fd676f5c494c5ad31a1e8f91ebf9fbadcbe898bf))
* **deps:** update plugin publishoncentral to v8 ([#699](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/699)) ([40e7361](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/40e7361f362c44dbe56c5657c3dd462f4b516055))
* **deps:** update plugin publishoncentral to v8.0.1 ([#705](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/705)) ([d6aa089](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/d6aa089ea5a37dba32b811768c921d527f2c61d1))
* **deps:** update plugin publishoncentral to v8.0.2 ([#720](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/720)) ([6a6c514](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/6a6c514f043738271c6bf1dfe8df18773a212865))

### Build and continuous integration

* **deps:** update actions/setup-node action to v4.2.0 ([#725](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/725)) ([58a1b4a](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/58a1b4ae784fdf0007151dd89b13dfa5cb340c14))
* **deps:** update danysk/action-create-ossrh-staging-repo action to v1.0.1 ([#702](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/702)) ([ca46f6a](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/ca46f6a6f1db3173268c5a674e263967a30c3428))
* **deps:** update danysk/action-create-ossrh-staging-repo action to v1.1.0 ([#706](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/706)) ([77ee2df](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/77ee2dfb35eec44fe93cafc46ffdc12f1d865336))
* **deps:** update danysk/action-drop-ossrh-staging-repo action to v1.0.1 ([#703](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/703)) ([8d7c1f6](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/8d7c1f6f95ccf0cf1c76cef92ad37c4d0b613b5e))
* **deps:** update danysk/action-drop-ossrh-staging-repo action to v1.0.3 ([#704](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/704)) ([ca64c2b](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/ca64c2ba8cd9b86fd3714cacc99924ebc1c28ea7))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.6.0 ([#707](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/707)) ([1de1dd6](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/1de1dd6a2cb99feac57c04bcb9f112b23263ddc0))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.7.0 ([#708](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/708)) ([85aef4a](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/85aef4a992195960e1bb0d5c5bc30b16e08149d1))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.7.1 ([#711](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/711)) ([5b03047](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/5b03047710b92c382d7278913c21c64d863ac20e))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.7.2 ([#714](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/714)) ([e508a08](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e508a081226487a5a420a957fc13f734ff8b4e54))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.7.3 ([#719](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/719)) ([06fab06](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/06fab06fec36a06f0e6abbca0e28a3c568ca9e68))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.7.5 ([#721](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/721)) ([8d40b46](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/8d40b46b8a3fb7ae60c41b56a960f25f3e6da5f3))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.7.6 ([#722](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/722)) ([5cc2e3c](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/5cc2e3cdcc3bdf47d542ef144f468963b500d6e3))
* use curl to open the staging repo ([#701](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/701)) ([3a9335d](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/3a9335d6bb9157e7e3921f6123ee3803892cdc3e))

## [0.2.6](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/compare/0.2.5...0.2.6) (2025-01-08)

### Bug Fixes

* save the repo ID in CI ([9f507f8](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/9f507f884170a92d1d0e9261a6c5ed3f00689edc))

## [0.2.5](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/compare/0.2.4...0.2.5) (2025-01-08)

### Dependency updates

* **core-deps:** update kotlin monorepo to v2.1.0 ([#663](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/663)) ([f881893](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/f881893ee33107a71ae962d96af2068ebdf00f96))
* **deps:** update plugin kotlin-qa to v0.77.1 ([#671](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/671)) ([cd7a599](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/cd7a599c849089180d2269e32d3b6432b244db1e))
* **deps:** update plugin kotlin-qa to v0.78.0 ([#679](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/679)) ([9436fd6](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/9436fd6aa2d56a01c71ea4adf53af5565b50dbfc))
* **deps:** update plugin publishoncentral to v7.0.5-dev0w-f7d1ad3 ([#697](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/697)) ([4ee0167](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/4ee0167f82a7a8def8d18b0ceb36c9bcae32f963))

## [0.2.4](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/compare/0.2.3...0.2.4) (2025-01-08)

### Dependency updates

* **deps:** update dependency gradle to v8.12 ([#689](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/689)) ([3b49084](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/3b49084a1da05d92f3f8b5448178575694835f85))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.117 ([#691](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/691)) ([6f8f3ed](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/6f8f3ed63c14df0cf502436b97cd4d673b42c067))
* **deps:** update plugin npm-publish to v3.5.0 ([#692](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/692)) ([ea118ea](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/ea118ea11be16a1dbae214afe745b8b0094b1a22))
* **deps:** update plugin npm-publish to v3.5.1 ([#694](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/694)) ([217c437](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/217c437c5cc29aab8651af3b1ca345cd6c4f21a4))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.0.17 ([#685](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/685)) ([2fabf93](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/2fabf93c583058be5b53e2c4a8eaa1985ff0a719))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.0.18 ([#690](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/690)) ([fd09f00](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/fd09f005c658f703dd3905cff253ce92e3b6eb74))

### Documentation

* switch to Dokka v2 ([#693](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/693)) ([3810319](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/3810319aa11b6ddac3e32a43cc2f2af3eb0923bc))

### Build and continuous integration

* add a `yarn.lock` actualizer ([3c8f71d](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/3c8f71d6ab20611269b0850eb19bfd967b9ffcd5))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.5.26 ([#686](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/686)) ([6a01104](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/6a0110452ec4d31bb9ee7dc12cf5aad70d58ae73))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.5.27 ([#687](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/687)) ([26f7750](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/26f7750825f53303e27a22ab5eb86b21e3604de0))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.5.28 ([#688](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/688)) ([6f46780](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/6f46780c3705f16bda86da5170129f72c7191a2a))
* temporarily disable `allWarningsAsErrors` on test compilation due to kotest/kotest[#4521](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/4521) ([4ae15e9](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/4ae15e9899f48c86329f319741d7d5ed11e6d8bb))
* work around kotest/kotest[#4647](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/4647) ([2d1cfcb](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/2d1cfcbfa21e2137ac0603fb3e7e8ad6c73a340f))

### Style improvements

* disable `ktlint_standard_class-signature` on kotlin tests as per [@paul-dingemans](https://github.com/paul-dingemans)' suggestion in pinterest/ktlint[#2902](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/2902) ([7bb33d5](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/7bb33d5a6e91a4075ed21f57a9b783fbf403c825))

## [0.2.3](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/compare/0.2.2...0.2.3) (2024-12-16)

### Dependency updates

* **deps:** update dependency gradle to v8.11 ([#635](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/635)) ([3e5435e](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/3e5435e036b65a6de131eab787e6eb32974b4440))
* **deps:** update dependency gradle to v8.11.1 ([#650](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/650)) ([d221201](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/d2212017ddb4ec4728112a8717a86f55788e2af4))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.115 ([#636](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/636)) ([61f1ce0](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/61f1ce03ef28a3add5541a633d526082f68ec069))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.116 ([#675](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/675)) ([a068c02](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/a068c02045c85b8c94bde852b79779a5b1904d82))
* **deps:** update node.js to 22.12 ([#667](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/667)) ([bd74e56](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/bd74e561feae83116cd5b395cb3797a6d47f90e9))
* **deps:** update plugin com.gradle.develocity to v3.18.2 ([#638](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/638)) ([8e4f559](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/8e4f559811bc73766d6fb1cb73d71cf06343ec40))
* **deps:** update plugin com.gradle.develocity to v3.19 ([#683](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/683)) ([64ddf07](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/64ddf07a984c176758f05e386c91f4160bcd8fa6))
* **deps:** update plugin kotlin-qa to v0.70.0 ([#643](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/643)) ([a5084db](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/a5084dbcc4f3315eb3101f7be2c5f2f4b61193dc))
* **deps:** update plugin kotlin-qa to v0.70.1 ([#644](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/644)) ([0ee8798](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/0ee87980f9fc4a76296bbadb4895d41477645cd4))
* **deps:** update plugin kotlin-qa to v0.70.2 ([#655](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/655)) ([439038c](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/439038c89342b81639595eeeb302a83029b84953))
* **deps:** update plugin kotlin-qa to v0.76.0 ([09d2547](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/09d25475475705c83410bb877d0b89c5a4d5a284))
* **deps:** update plugin multijvmtesting to v1.3.0 ([#634](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/634)) ([10883dd](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/10883dd56f71f12c1bc1458ac187c309f135fcfb))
* **deps:** update plugin multijvmtesting to v1.3.1 ([#645](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/645)) ([b5c56ca](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/b5c56ca8bb0b6f04f11b6f534ce6b0708c5146e0))
* **deps:** update plugin multijvmtesting to v1.3.2 ([#652](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/652)) ([68893f3](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/68893f3bc3e8a6ae7cfd73f0f48c9b50679d3475))
* **deps:** update plugin multijvmtesting to v2 ([#668](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/668)) ([25d7c5f](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/25d7c5ffd542af10c9a8356aa4126788929bd4bc))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.0.14 ([#647](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/647)) ([8bc7c9f](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/8bc7c9f6bd4f2cd430e740a7b63a7eba882f6ae8))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.0.15 ([#653](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/653)) ([4277107](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/42771073436bcf45822e0848c8b008d1ba9322e2))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.0.16 ([#680](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/680)) ([5c09055](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/5c0905541f8b17033f6e945386226eea194f2a2c))
* **deps:** update plugin org.gradle.toolchains.foojay-resolver-convention to v0.9.0 ([#665](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/665)) ([3ae5156](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/3ae5156be565a606b013fc5df86b83ec36a0e9f8))
* **deps:** update plugin publishoncentral to v5.1.10 ([#646](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/646)) ([8bd95a3](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/8bd95a388665e9656f939c17fd6248414a4c8792))
* **deps:** update plugin publishoncentral to v5.1.11 ([#654](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/654)) ([e8e3a5b](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e8e3a5b96f2698e3179307c5133baf06a6cef2f5))
* **deps:** update plugin publishoncentral to v5.1.9 ([c3c4840](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/c3c4840977e01488aca27bc3bd0e336537933e1b))
* **deps:** update plugin publishoncentral to v6 ([#666](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/666)) ([f3e589f](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/f3e589faf32b02f29068bbfb735e12d8c31ef6de))

### Documentation

* **deps:** update plugin dokka to v2 ([#684](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/684)) ([e48f5c1](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e48f5c17e2b6073a4912988e9a8d31d0d7f042ba))

### Build and continuous integration

* add a forced cleanup job to keep OSSRH clean ([caff34f](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/caff34fbe96edb20fe835f665c74e5a57c786989))
* add CODECOV_TOKEN ([426c3c7](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/426c3c78990c91898ff8cbf7b715b33ed63e38d2))
* add gradle wrapper's `distributionSha256Sum` ([3c38378](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/3c383786c104c4d1ced9e5dacfc226efff5ca251))
* cleanup ([1e677d5](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/1e677d55905838519b7410c3702c011f4bbf9458))
* deploy only on macos and in non-pr context ([c23329a](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/c23329a20c21266f6324230cd1fed59b38b59bdd))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.5.13 ([#637](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/637)) ([b7e7deb](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/b7e7deb54063f9ce183c6c17d916032a6c2231be))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.5.14 ([#639](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/639)) ([8ac5d14](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/8ac5d1478c4831ac49dcbb9808e400611f1e4cb2))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.5.15 ([#640](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/640)) ([01fe97d](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/01fe97d3a2d757a4ae980d370c6f05403c7341bd))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.5.16 ([#641](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/641)) ([321ee29](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/321ee29ddbebefe0b42769b5bad9fb056b839cae))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.5.17 ([#642](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/642)) ([dc0ca52](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/dc0ca527c2b32a57e80dad6b13ba522b4bc04aa9))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.5.18 ([#648](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/648)) ([b6933ed](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/b6933ed665b46e36563cc821ee938789312491d3))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.5.21 ([#649](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/649)) ([f879807](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/f879807a226ba5176044989e1df7d52e668604eb))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.5.22 ([#651](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/651)) ([8265c5c](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/8265c5c5856c6ee3c7230a7b8d36c3e78b89d7f2))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.5.23 ([#656](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/656)) ([bd7e09c](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/bd7e09c06aeddb6b715b79908657a5b043bab8c5))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.5.24 ([#669](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/669)) ([d167648](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/d1676484332eb12d146a723aa36b4e2ff84f839f))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.5.25 ([#672](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/672)) ([99576d4](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/99576d44d287dabe15345d59c5dd105a80408629))
* disable gradle chaching ([#681](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/681)) ([b0c712e](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/b0c712eff84d61872f67f9de5f97dbc6690b131b))
* do not retry to release in case of failure ([1f5f639](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/1f5f6394ea0aa89f73fa6acb5d26911b3a2aee2f))
* drop unreleased staging repos on OSSRH ([#657](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/657)) ([a6cc19f](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/a6cc19f028cc5b48df49e301c6679fa36af7162c))
* enable all publication targets since it will be performed by a macOS runner ([d6e043d](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/d6e043d8c4d68e3e01b6c8e6b5d060d62a9f642b))
* fix precompute version ([bc4d43a](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/bc4d43a96e64b2dcd21b68f1bdbc163bea948e96))
* fix problem with staging repository passing ([d4e9cfb](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/d4e9cfb5dfea8a29751b9bfe9a143861be118477))
* fix release step ([2c84248](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/2c842483eef02bb47e39d10a2f2fed5a7659a32d))
* full node version ([9f504a9](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/9f504a931bfc22d9676a260aaaa40fad04b72f53))
* remove android target and enable multiJvmTest ([d474a5a](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/d474a5a792fd49c91303bacaa87960dcdd647660))
* repo checkout ([3aed676](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/3aed6763feece8c0a00094d3ab50341590f69fe5))
* revamp template excluding android target for KMP library and enable multiJvmTest plugin ([#633](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/633)) ([671cee0](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/671cee0e70f3317616242c17fb4a95531de0b475))
* sensible task as last operation ([b4d5685](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/b4d56853767fb28370918d98a95303a155533ff1))
* simplify workflow for build, test and publish KMP library ([636694e](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/636694e1a9f7d177d9e897a1b91581433b65c5ff))
* use gradle caches ([1445e95](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/1445e95c999184e95e62e9cce0aa46d4232add1a))

### Style improvements

* remove commented code ([b8d5dca](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/b8d5dca68d9b865efa714dc3494bdbb3eb6d3e25))

## [0.2.2](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/compare/0.2.1...0.2.2) (2024-11-05)

### Dependency updates

* **core-deps:** update kotlin monorepo to v2.0.21 ([b97ce53](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/b97ce539d5fcc5a35eb82573d83c68745e7999a2))
* **core-deps:** update kotlin to v2.0.21 and kotest to v6 ([aa6e715](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/aa6e7151419722a64d06feaeded60d28ca43d4a3))
* **deps:** update android.plugins to v8.6.0 ([05b805f](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/05b805f3587e781bfdfe1ddc61817703e5d305bc))
* **deps:** update android.plugins to v8.6.1 ([5a93af4](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/5a93af40a418f8ba655bc084f05563508e83c2ae))
* **deps:** update android.plugins to v8.7.0 ([e9aa49f](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e9aa49fd9a9ec9769171f23940d1a2f992460533))
* **deps:** update android.plugins to v8.7.1 ([9944050](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/994405090193639ab3209f2e7d68b2ee3f437987))
* **deps:** update android.plugins to v8.7.2 ([9161950](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/91619503f507c96a15d556d309a1dd05cbc73060))
* **deps:** update dependency com.android.library to v8.5.2 ([6b5e083](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/6b5e083b2bb5c1810997cfa5b72aeddbc0d7aab4))
* **deps:** update dependency gradle to v8.10 ([f6a43bb](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/f6a43bb1070ce9a79e39ac90798c858f384d5a80))
* **deps:** update dependency gradle to v8.10.2 ([bd7848d](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/bd7848dcdf9155be445bb908b5c549ed8c9fdfe7))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.100 ([fc5c86a](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/fc5c86a3a6db9e8167e2c1b51524201b527951f6))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.101 ([5e24e8b](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/5e24e8bf7478c1c3406e03058289142a88bb06c8))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.102 ([280f3da](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/280f3da3a1a8cf18c95f0f714b4c3ec101192d74))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.103 ([44ee0e4](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/44ee0e4e509fad02ea870b77d17b1cd8f812766a))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.104 ([73821ab](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/73821ab4b51e59e7f539d92f2dd3c05f5a15c2fa))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.105 ([f5e3a96](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/f5e3a9624b3506fb070ca98bcbdf03c10c4eb3b9))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.106 ([0a2821b](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/0a2821bac390189b24377e1b98485b1c5500fdfa))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.107 ([42808fb](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/42808fb2ecba93730fe767079c3a473b7691b408))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.108 ([78556ab](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/78556ab5eb61515a18777fa6a0046ebe35c541df))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.109 ([4814651](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/4814651ea658f605efd6c2d43a7c918ef66625b3))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.110 ([85441da](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/85441dac92ce469314f4b2f0b5ce292c222e9048))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.111 ([01e2f73](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/01e2f7355878a5d1950064f402163cf2224002b0))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.112 ([0b29717](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/0b2971743aaaa3090e5830571bff78203ff2211f))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.113 ([7d6a6f8](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/7d6a6f840b8a61a018efd026a40cf4dc4f13e4f3))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.114 ([6fea09d](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/6fea09d56b5f384bdbbf7287e2b3dbad60ce3476))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.96 ([7c0bd08](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/7c0bd084290ae4113b149f31ca52a953c2acd7e0))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.97 ([372e21c](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/372e21c5f976fd48709350226f755a26328a70bd))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.98 ([dc61a36](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/dc61a3631b5b7217dbdd77372c92e0e028d76518))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.99 ([b53f502](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/b53f5020cdb8772ef6edf6331a8b14dc1e9541cb))
* **deps:** update node.js to 20.17 ([6dbadec](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/6dbadec1c5a31364f467dc4ccae807086d34673c))
* **deps:** update node.js to 20.18 ([5e71475](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/5e714756a9efb3d49a528bdea4f7469b948222f6))
* **deps:** update node.js to v22 ([233e4db](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/233e4db7d546228c3c3f0a77b327994ba48eb230))
* **deps:** update plugin com.gradle.develocity to v3.18 ([3299b7d](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/3299b7d6d99f7e5bd423b01ee00990f8fae5166b))
* **deps:** update plugin com.gradle.develocity to v3.18.1 ([dbd47ff](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/dbd47ffee590b047556d2dcb00406022e4e2188c))
* **deps:** update plugin kotlin-qa to v0.65.2 ([246d4a6](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/246d4a672925faac56a94bfddfb958faff66ef47))
* **deps:** update plugin kotlin-qa to v0.69.0 ([03ae6a4](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/03ae6a4e668e1eb1a4cf89c732994bf32e3c9a4c))
* **deps:** update plugin multijvmtesting to v1.2.4 ([04cf4ad](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/04cf4ad312774e6ea10b50a4725547c5fcc49e77))
* **deps:** update plugin multijvmtesting to v1.2.5 ([e59c130](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e59c13012336b2f46d0242ffc7d667f20327c63f))
* **deps:** update plugin multijvmtesting to v1.2.6 ([1564f61](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/1564f61ecc49a345c20b3618be7700077d1cdd1b))
* **deps:** update plugin multijvmtesting to v1.2.7 ([16c033d](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/16c033ddc1af45a5dbbd751d12e18c91a88e207b))
* **deps:** update plugin multijvmtesting to v1.2.8 ([5154aaa](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/5154aaa343d22226942007e101a345b9f3189c14))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.0.10 ([51b6534](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/51b6534a8dec331f81eea2a0b13f1d0b65c85bdf))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.0.12 ([5a9c0de](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/5a9c0de5fa721fbfd8cd1c2d91be88c170e986e3))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.0.13 ([92b3cbf](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/92b3cbffcef4a2ae869126d56b6cbc513fb0535a))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.0.9 ([b453c80](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/b453c80c565cb66afaffee986be78bdc841f3547))
* **deps:** update plugin publishoncentral to v5.1.5 ([3b5382f](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/3b5382f769ef76225a070a894a576b121156b174))
* **deps:** update plugin publishoncentral to v5.1.6 ([61b413c](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/61b413c8494b7d64da1f12c3a7e35700e901f9f8))

### Build and continuous integration

* **deps:** update actions/checkout action to v4.2.0 ([89d2799](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/89d2799bdf9120b4991f5bd9ebb657336b43e6ed))
* **deps:** update actions/checkout action to v4.2.1 ([5afbc8a](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/5afbc8acf9a39b64c75cf6c3ba7172957e362fd4))
* **deps:** update actions/checkout action to v4.2.2 ([7afd2fe](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/7afd2fed7985636a0c63c0e916033d18f86f7bf2))
* **deps:** update actions/setup-node action to v4.0.4 ([38d3707](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/38d37071c814c10023699896010923c89c8de7e0))
* **deps:** update actions/setup-node action to v4.1.0 ([cc12ab6](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/cc12ab6745d308d183bf63c145a7be251f4c8d6f))
* **deps:** update danysk/action-checkout action to v0.2.20 ([bbc5f72](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/bbc5f72ed81dfed6ff799d40a63bc4f72770fc42))
* **deps:** update danysk/action-checkout action to v0.2.21 ([da5e940](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/da5e9408bcffe4cf53c9d0e61c23c950892b296a))
* **deps:** update danysk/action-checkout action to v0.2.22 ([5e80179](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/5e80179b11993ca667d9c29200f3b294482c167c))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.5.10 ([520a7f0](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/520a7f0958c789de30765bb6e09bbb8a1da52b48))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.5.11 ([233f2ea](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/233f2ea08b6454437385fcff4955bb972a395822))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.5.12 ([d0c8824](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/d0c88249cdee4a147a595ddcbc948e3897be435d))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.5.3 ([f118d72](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/f118d723734c08723043f927ddee81c7b8ee906b))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.5.4 ([842ecf3](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/842ecf358267d43038fa82fa5026670037d8d830))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.5.5 ([01f12e1](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/01f12e13a65db93fb8f531766f238fa5249eba8c))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.5.6 ([5d2d362](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/5d2d362c7ef74ca6592ccef7a63d24d778c9ee0d))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.5.7 ([2fac551](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/2fac5511041f5788c7d621d71bce9dbf1d37d9fe))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.5.8 ([d9fd0e6](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/d9fd0e63f6f3a73e3082d037dbb2abad89ff94f3))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.5.9 ([9dac6ef](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/9dac6ef53f27e06bb729122f1a19356c363e06ea))
* **deps:** update dependency ubuntu github actions runner to v24 ([c0e8a09](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/c0e8a0970b229180895bfff2538f0f6a1ec91de5))
* **deps:** update nicolasfara/precompute-semantic-release-version-action action to v2.0.2 ([0c06bdd](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/0c06bddf3b39587986d3135fee43f8aaa23d7c52))
* drop Android-specific support ([d4841c3](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/d4841c3b1a2c23b137602e92a57300f4b7f4d94e))
* enable compiler options for all the enabled targets ([#538](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/538)) ([6a84288](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/6a84288d60c9c0e7b24fdde5b82a3e1b5ea5b044))
* refactor concurrency groups to keep renovate from merging bad PRs ([#606](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/issues/606)) ([e697241](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/e697241c8dfddad9276dc12de40ec45fd6543f7d))
* **renovate:**  use `with` when importing the configuration instead of `assert` ([c27ca2b](https://github.com/DanySK/template-for-kotlin-multiplatform-projects/commit/c27ca2b723040f6160a4fe27d440fdffa4486dd2))

## [0.2.1](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/compare/0.2.0...0.2.1) (2024-08-06)

### Dependency updates

* **core-deps:** update kotlin monorepo to v2.0.10 ([898fc7e](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/898fc7e48a28e720778acb4fcf470ec42babcd05))
* **deps:** update android.plugins to v8.4.1 ([65e262f](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/65e262fcf2010f401f82bceb4aa00e096b5ff3a3))
* **deps:** update android.plugins to v8.4.2 ([2ce2d44](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/2ce2d44db3c563c790aa9bcd872c6008f2221b21))
* **deps:** update android.plugins to v8.5.0 ([36b9a22](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/36b9a22bc1268074911b79633d918d292b6736d3))
* **deps:** update android.plugins to v8.5.1 ([6185314](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/61853145f16e2a85cd3b9bf70f67e1067f88925e))
* **deps:** update dependency gradle to v8.9 ([358a46b](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/358a46b8a5c90298d1c029d4b7545feeb5be3fab))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.87 ([b30faf2](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b30faf267c962483eba53c11775b098e038b537c))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.91 ([1d099a9](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/1d099a95a5dfdc2e301aa71f5d2692afaa2ba33b))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.92 ([be7ffb4](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/be7ffb4d1ce0f2a5aa42cdb14317b4e5d92129b5))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.93 ([3b72f06](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/3b72f06c0b5f7a003c68aa367bb7026981c45278))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.94 ([ce512c6](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/ce512c61af25edf69cf078b08075909c82955e99))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.95 ([d4cc245](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d4cc2457860ab247f13d713894da505f84d4bf58))
* **deps:** update kotest to v5.9.1 ([14ba183](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/14ba1831fdfa6a00861f1cbc72ba777c63356a1f))
* **deps:** update node.js to 20.15 ([0c5f4fe](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/0c5f4fe36853e271ed1f303b04c28e23ee0f5b9b))
* **deps:** update node.js to 20.16 ([ee88de1](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/ee88de19b0ab41cc21b531ac774d9fb064738c0c))
* **deps:** update plugin com.gradle.develocity to v3.17.5 ([97ec34c](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/97ec34c0bf54efaa95d925c64c34a68cfbbccd53))
* **deps:** update plugin com.gradle.develocity to v3.17.6 ([ac84c97](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/ac84c976c0136adb244d44ee1e204180376f38e8))
* **deps:** update plugin kotlin-qa to v0.62.3 ([44a8afa](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/44a8afa19fb8c7ab76dc12a68b4e6cf4658b456a))
* **deps:** update plugin kotlin-qa to v0.62.4 ([aadf3dc](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/aadf3dcd400a322c45b03c9cfce80efd8a388414))
* **deps:** update plugin kotlin-qa to v0.63.0 ([4287a30](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/4287a306cdb473ed85fe5b210f7903796e42aeed))
* **deps:** update plugin kotlin-qa to v0.64.0 ([e3124e4](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/e3124e4619b942fc277aa02e779977d2fbf1b1b6))
* **deps:** update plugin kotlin-qa to v0.64.1 ([ea2f182](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/ea2f182dae7ab4db0acf710bc167c98dee00f4f2))
* **deps:** update plugin kotlin-qa to v0.64.2 ([d9c77b2](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d9c77b2e174530921e53f1161aa4d439e507f79d))
* **deps:** update plugin kotlin-qa to v0.64.3 ([e62f865](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/e62f86575848345e3a3e6589954dfdf3a4a70c97))
* **deps:** update plugin kotlin-qa to v0.65.0 ([89a7cd2](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/89a7cd294d478c5eac905d06be40b978c32482eb))
* **deps:** update plugin kotlin-qa to v0.65.1 ([e3ad229](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/e3ad229d727a3227fdb1695625ddec45fb08f529))
* **deps:** update plugin multijvmtesting to v1 ([350f502](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/350f502ed16c83217d374f1a56ff1af5a836c73d))
* **deps:** update plugin multijvmtesting to v1.1.1 ([b053ac0](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b053ac0aa7c470a92173efa861535c3453851793))
* **deps:** update plugin multijvmtesting to v1.2.0 ([4fcc321](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/4fcc321bd933e951f572c68a22ebce9e7b58debd))
* **deps:** update plugin multijvmtesting to v1.2.2 ([d989566](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d9895669edadd15208d300f264771eca9b67e420))
* **deps:** update plugin multijvmtesting to v1.2.3 ([420f7e8](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/420f7e807ede0facb71c8459ecaf9544ca847929))
* **deps:** update plugin npm-publish to v3.4.3 ([0c04d87](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/0c04d87425a59d27af68d9358cf670882c1f54e5))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.0.8 ([188132f](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/188132f02422549a95e1e8f61c4a920026237470))
* **deps:** update plugin publishoncentral to v5.1.3 ([be9a7db](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/be9a7db9ab10e13d9a8a4156e80a3adc4e5d5f1d))
* **deps:** update plugin publishoncentral to v5.1.4 ([d143b24](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d143b24be0c77768f4ab471b1b3a76fd5418914b))
* **deps:** update plugin tasktree to v4 ([932501d](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/932501d798a1460619bcb48637092f88d3e5d1d4))

### Build and continuous integration

* **deps:** update actions/checkout action to v4.1.7 ([c6fed00](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/c6fed00e8796c8189042785bbe1bed395d76153b))
* **deps:** update actions/setup-node action to v4.0.3 ([7bfc367](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/7bfc367c91f30d025cf5b20c2ac303d6e551cece))
* **deps:** update danysk/action-checkout action to v0.2.19 ([e7dc570](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/e7dc570078cac631c6a3d9b2565bbcd997d09d05))
* **deps:** update danysk/build-check-deploy-gradle-action action to v1.2.13 ([d7ae149](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d7ae149db701d6fb3d484aff3e6e5575ce07aafa))
* **deps:** update danysk/build-check-deploy-gradle-action action to v1.2.16 ([b9e78f9](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b9e78f9643d2b5e0491efd0037b7b6f515adec0c))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2 ([0982527](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/09825277df822f02a080a409da3c68ca89bf2434))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.2.19 ([a5a0d12](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/a5a0d12f12db3aab3d8df6c727ffb20d07064218))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.2.20 ([25e3995](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/25e3995b50c6bee1c2faa3e07b9740c3fc02e665))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.4.21 ([e8b4a87](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/e8b4a876b597a031e590cd9411ba44f0f2619248))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.4.22 ([5640a26](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/5640a262706167a325cc2e86b261b8b90564f61c))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3 ([284f231](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/284f231737c698227321c86715e44a3ad8e44be8))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3 ([06c0a1f](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/06c0a1f4e6b961b1c6c1f6c0a0edb08b0a222e05))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3 ([2b28b94](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/2b28b94608a33e236913e0abe0254b3cf720e0ba))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.1.0 ([f86c7c8](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/f86c7c8010c886d55904205fce2b0f8a834f3646))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.3.0 ([76ae898](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/76ae898ac662025cfbf848184f44f7c15488960f))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.4.0 ([ecf10bb](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/ecf10bbf92787bc66f236a3fd121d38e10505ac2))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.5.0 ([5f5deae](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/5f5deae81a461ad088fe8e32ea7c3b019e562944))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.5.1 ([3f7b944](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/3f7b94482633d942de608e92de04807f9e0900ed))
* **deps:** update danysk/build-check-deploy-gradle-action action to v3.5.2 ([2a09605](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/2a096052722c21e791d1519dbf30f30795b1120e))
* **deps:** update nicolasfara/precompute-semantic-release-version-action action to v2 ([3ec9ebe](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/3ec9ebebce870afe6c68483cf795fecd5b251a59))
* explicitly read the username from the repository secrets ([d0e42cb](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d0e42cbb22f8245677e22875e7a4366a4eb3d043))
* install the version of node from the package.json ([d9acdda](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d9acdda492ba9ac44abb88b3570bcc7027d3559e))
* **release:** switch to a ECMA6-compliant semantic release configuration ([8dd442f](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/8dd442f12a24b730f544bd9b08c0bcd221c46f0f))

## [0.2.0](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/compare/0.1.26...0.2.0) (2024-06-08)


### Features

* enable android target and adapt the build to kotlin 2 ([7c3b359](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/7c3b35952534b276a489dc32f4e6e35ebf48a7ac))


### Dependency updates

* **deps:** update dependency gradle to v8.8 ([c377365](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/c37736559ddd3c94f44054207f9955eb6ac59685))
* **deps:** update node.js to 20.14 ([b4eefcc](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b4eefccf1a2ff638718cdb560ff737262c82c5cb))
* **deps:** update plugin gitsemver to v3.1.7 ([e1533e0](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/e1533e0a01f0c7c2e5bd5bc503b08bc2fe365542))
* **deps:** update plugin kotlin-qa to v0.62.1 ([789f346](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/789f3468e92d2f3958ba93a3d844eba935b357b3))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.0.6 ([55130d6](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/55130d614488ef9d352e8783264df74dc96e4862))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.0.7 ([487f9cb](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/487f9cbbebb64b7d30e948c339f56663061571ec))
* **deps:** update plugin publishoncentral to v5.1.2 ([175eb2e](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/175eb2ec91a56601dd56f9c73ee590a923bc27e4))


### Build and continuous integration

* enable binary executable for native and JS ([df4b14c](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/df4b14cc7d0c9c5086cbdf8dad6f0c41be00b2af))
* migrate to develocity plugin ([d8b977c](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d8b977cb721c9eee247ffb68fc9c8ae1097e2092))
* reduce boilerplate ([e31f95d](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/e31f95dee2926d69080c12b1e12e160bbc1eef2f))


### General maintenance

* exclude .kotlin folder ([a8539e9](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/a8539e9d04071265a6aa8a1e26e76caecd007c2f))
* solve deprecation warnings and opt-in for expect/actual ([418af5c](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/418af5cd374e6a0c0cb5cb2b6aebc22f88c07a56))

## [0.1.26](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/compare/0.1.25...0.1.26) (2024-05-21)


### Dependency updates

* **core-deps:** update kotlin monorepo to v2 ([61235f7](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/61235f776bbbf4daf3cfa57e862c0b55d2ace0f6))
* **deps:** update kotest to v5.9.0 ([3e725e6](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/3e725e66eb19bca3e13d74262bc693ea36b7c796))
* **deps:** update node.js to 20.13 ([e61a8ff](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/e61a8ff0608c71d3341c67e3c8613602c37a00a8))
* **deps:** update plugin com.gradle.enterprise to v3.17.3 ([38dfe1c](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/38dfe1c882bb7f65ef41abe6b3b69e7a74355474))
* **deps:** update plugin com.gradle.enterprise to v3.17.4 ([dc8564d](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/dc8564d18ebfabba08b136fe2ec289cd76a77308))
* **deps:** update plugin gitsemver to v3.1.5 ([b6a05b5](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b6a05b59617dbdab7bfef77456fdee5962faa877))
* **deps:** update plugin gitsemver to v3.1.6 ([4ce755b](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/4ce755b3bef1c4f7b5b0d1134b94d0bd25427a2c))
* **deps:** update plugin kotlin-qa to v0.61.1 ([2b61fe2](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/2b61fe27c02eeba028d95ef2a003f680307f7c7e))
* **deps:** update plugin kotlin-qa to v0.62.0 ([fbe94ff](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/fbe94ff530e0e493f07210bfe968e6836ff58a63))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.0.5 ([4686bd7](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/4686bd7352856b4296f37a4c89c85577b7f3b505))
* **deps:** update plugin publishoncentral to v5.1.1 ([6a39369](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/6a39369636b77bb8b7affebed70a8acb3fec9822))


### Build and continuous integration

* **deps:** update actions/checkout action to v4.1.5 ([fb9f4df](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/fb9f4dfef278548d175d5d7fe57ecb0c4c69b3b9))
* **deps:** update actions/checkout action to v4.1.6 ([ac8eb80](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/ac8eb80c22e82ec0caa33efdff05688d19e9c6f2))
* **deps:** update danysk/action-checkout action to v0.2.17 ([e6080a8](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/e6080a88c766b8d40f39095cb87782bc18aa7b8d))
* **deps:** update danysk/action-checkout action to v0.2.18 ([2ec20ba](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/2ec20ba9bcf26984b2b7dfe32727424816905d4c))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.4.19 ([e0f71b8](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/e0f71b8e02aa1a0a6575fc4fd23ebb354dbc76eb))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.4.20 ([9dd89cf](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/9dd89cf1ccb43b27d61d6f3a05411c776e75550d))

## [0.1.25](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/compare/0.1.24...0.1.25) (2024-05-07)


### Dependency updates

* **core-deps:** update kotlin monorepo to v1.9.24 ([fddf1c4](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/fddf1c4b04cd639422d007d9def973f53b26d9f3))
* **deps:** update dependency gradle to v8.7 ([34a1999](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/34a1999449db4381c56909fc9acb8be3aec1c753))
* **deps:** update dependency io.kotest.multiplatform to v5.8.1 ([34eec6d](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/34eec6da824e41405cb19f48e2dd71decc53754b))
* **deps:** update node.js to 20.12 ([2ab9e8b](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/2ab9e8b9ed3b3f9597bed6a6b2206df7e5fc7fee))
* **deps:** update plugin com.gradle.enterprise to v3.17 ([e743889](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/e743889392855e9c71efb916ff3b4b3d00179aff))
* **deps:** update plugin com.gradle.enterprise to v3.17.1 ([709fc83](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/709fc832729860a5809d1951e4f5eadce14f01e6))
* **deps:** update plugin com.gradle.enterprise to v3.17.2 ([565513d](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/565513d4ec6cbcd64da3f02e45f34fe2a2619d2c))
* **deps:** update plugin gitsemver to v3.1.3 ([95c60fc](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/95c60fc782463494c481ebf9119c1ab7676b007d))
* **deps:** update plugin gitsemver to v3.1.4 ([239dfba](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/239dfba5105b0cef5f75d33cae297313a8187f3e))
* **deps:** update plugin kotlin-qa to v0.60.3 ([a1b2453](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/a1b24539cbc285b1762fe32aa67c24b8d46f52d8))
* **deps:** update plugin kotlin-qa to v0.60.4 ([487872d](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/487872d9dcc072859667fa08b9be483889baff2a))
* **deps:** update plugin kotlin-qa to v0.61.0 ([cc8c64f](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/cc8c64fb87790ce17487d8ccf0018a484445f801))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.0.3 ([066541b](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/066541b0ff9f35338dcca253852048eee863a67e))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.0.4 ([d0d8c25](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d0d8c2541e25501df49128430eb34642effe84be))
* **deps:** update plugin publishoncentral to v5.0.25 ([1cf08ff](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/1cf08ffa69e1518d75b97d85908dcfc14c63bb92))
* **deps:** update plugin publishoncentral to v5.0.26 ([0f6bd1e](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/0f6bd1ee52355dda0b0478c3997ee458418a84ab))
* **deps:** update plugin publishoncentral to v5.1.0 ([80aa14e](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/80aa14ec30adaf00dc8303bb6d62bf862b0fa2d9))
* **deps:** update plugin tasktree to v3 ([538fccd](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/538fccde739062d21afe9193bb14723f668ad3aa))


### Build and continuous integration

* **deps:** update actions/checkout action to v4.1.3 ([153ffdc](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/153ffdc5d362bb72e0d946e55ceb829eb1fd0781))
* **deps:** update actions/checkout action to v4.1.4 ([d4ca638](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d4ca6389dd5b882a57674ec28c9e6b88984d0631))
* **deps:** update danysk/action-checkout action to v0.2.15 ([cd3523d](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/cd3523da9d9c5872c4379c02e096f2217007bcfc))
* **deps:** update danysk/action-checkout action to v0.2.16 ([7955b45](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/7955b457961a4e977aee5ae629b2ce7db1e86e2c))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.4.10 ([616a2d2](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/616a2d2a147c1e4abe3dc540a6108b728400129d))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.4.11 ([f36143e](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/f36143e1804d7b1c5256c1aab132b4e795b414ec))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.4.12 ([8e720a3](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/8e720a3271873da4e82ab8f616e404c3d199398a))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.4.13 ([690d4ea](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/690d4eab32194f2393dd5ce578776f542064ef1a))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.4.14 ([18a1e68](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/18a1e685b3a4a58005b099db2d7780bc6198628e))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.4.15 ([b79130e](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b79130eb25f6240746041255fd821c7d5e6a831c))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.4.16 ([7f07744](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/7f077442caef52349f56e857a516046dd3ba7ae7))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.4.17 ([ea189cb](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/ea189cb123f3295b2181a9c233843e598d6bd9fa))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.4.18 ([d1bca67](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d1bca67c5c73e8c48e61b1f474436338a86cc188))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.4.7 ([08730ba](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/08730ba48af8813f6b3ac8907867559aae3ac6ef))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.4.8 ([1e00d29](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/1e00d29cf30680bf56a2e699ca8eaae71997881d))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.4.9 ([14cd9b0](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/14cd9b081ad074fa439e1617f52d1a8727dcdc43))
* **deps:** update dependency macos github actions runner to v13 ([510afd5](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/510afd56aeb90f7628f24b3552540630f56263fa))
* **deps:** update dependency macos github actions runner to v14 ([da369c0](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/da369c0828b0bb6c924e4e2cf6204ee7a073a68a))

## [0.1.24](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/compare/0.1.23...0.1.24) (2024-03-07)


### Dependency updates

* **core-deps:** update kotlin monorepo to v1.9.23 ([823692f](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/823692f30887680b8c672a7cb79be2c2c1c6b814))

## [0.1.23](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/compare/0.1.22...0.1.23) (2024-03-04)


### Dependency updates

* **deps:** update dependency gradle to v8.6 ([31a689e](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/31a689ecb19385a142578c87b984e8a73eacbe6a))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.85 ([107fe8a](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/107fe8abbd457f2f64d2cca2a349dd286d0c4bff))
* **deps:** update node.js to 20.11 ([8ff2774](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/8ff2774fb02b9ded7b5c336d4ec796fe8195fd8c))
* **deps:** update plugin com.gradle.enterprise to v3.16.2 ([cd3e994](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/cd3e994053afbd626a137141607c5bdc7ed7d8d3))
* **deps:** update plugin gitsemver to v2.0.5 ([c7a794b](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/c7a794be1622a20314c2dabb4d2ef8aa6a5f1eec))
* **deps:** update plugin gitsemver to v3 ([a6dc2c5](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/a6dc2c551daabf3b0a1b10456597809051f5c72b))
* **deps:** update plugin gitsemver to v3.1.0 ([726ff63](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/726ff632077f4f15a186ddc3f3ff803b41591892))
* **deps:** update plugin gitsemver to v3.1.1 ([e3f196d](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/e3f196d97dd0db5b90e33d74e5be0f449a9a37f4))
* **deps:** update plugin gitsemver to v3.1.2 ([6956e14](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/6956e14594aa115a93d218915e79d1bf6a9dfe58))
* **deps:** update plugin kotlin-qa to v0.57.1 ([99d5516](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/99d55167cc035d07d3580b9cf30fdf5c889999fc))
* **deps:** update plugin kotlin-qa to v0.58.0 ([efa273f](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/efa273fdb1cf5ccff08ffb558acabb9f47112dc3))
* **deps:** update plugin kotlin-qa to v0.59.0 ([86b50dc](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/86b50dcbc98bf08a4d1f452dad88afdbd9aa9ea0))
* **deps:** update plugin kotlin-qa to v0.59.1 ([deee96c](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/deee96cbe0ab4348210315c6eaa74aadf1256880))
* **deps:** update plugin kotlin-qa to v0.60.1 ([f369c6b](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/f369c6b7c3d832fe4b9aef203259490500d5cf9b))
* **deps:** update plugin kotlin-qa to v0.60.2 ([80cfead](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/80cfeadc2a1e256e6d27ebc5d055a4caf8e54885))
* **deps:** update plugin multijvmtesting to v0.5.8 ([7a8ea36](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/7a8ea360e49518c6b9b6382037c2534431245498))
* **deps:** update plugin npm-publish to v3.4.2 ([bd55c65](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/bd55c659c26d0e90c55167bf5f98c173f3ed1489))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v1.1.17 ([a39e322](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/a39e322e928cd0a21d11dee00d8ba9a227a9a750))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v1.1.18 ([6907d3e](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/6907d3e9910b5b29b53854d0191c68cc46d2d68c))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2 ([790ea6b](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/790ea6b575ff26fd42b3c19fecd24b357fd8f951))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.0.1 ([9daed06](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/9daed06c3bf4f57d1dd28058bb23df894059789d))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v2.0.2 ([4bc2427](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/4bc24277c95c0b1c6e105381a777c1ce5a6025ff))
* **deps:** update plugin org.gradle.toolchains.foojay-resolver-convention to v0.8.0 ([824f0c2](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/824f0c2873ce2463052b908f606b72c898e72c45))
* **deps:** update plugin publishoncentral to v5.0.22 ([f4f8766](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/f4f87660d8e900545cab8b59b17d6b7d00361b38))
* **deps:** update plugin publishoncentral to v5.0.23 ([3c18ef2](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/3c18ef2295b43f5323975f979cbc102679f7cce8))
* **deps:** update plugin publishoncentral to v5.0.24 ([0b72440](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/0b724403642aaff618832e87409c2e483fb14d06))


### Documentation

* **deps:** update plugin dokka to v1.9.20 ([342570c](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/342570cf517b00e22f92627da8c288d142459ebb))


### Build and continuous integration

* **deps:** update actions/setup-node action to v4.0.2 ([d7b2308](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d7b2308aec4890543d0562e5cf4548a2e2ed006f))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.2.13 ([93757dc](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/93757dcba989f4f5b63bdc0454475d8dead8fce2))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.2.14 ([52596c5](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/52596c56e8e64c3161cecd0aea64c3cc33217994))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.2.15 ([80e084a](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/80e084a2890bd9a46ca26c7625d61a56e69ba450))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.2.16 ([ee2a8d5](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/ee2a8d549833b0f0711dd3864bce0024833dc4e8))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.2.17 ([262d951](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/262d951abf258314ae1a1ed1bcbe70e11a5b599c))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.2.18 ([568e2b6](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/568e2b632cb79434488a715837ee72e81f4a5741))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.2.19 ([60ce851](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/60ce85141c1a65f50625b1a3c1b9f71fb409b0df))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.2.20 ([ed5ad1c](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/ed5ad1ce10a662b1e10056130288be961523718f))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.4.0 ([d033b0f](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d033b0fdd55328d80c65190d94367a33b87dfc28))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.4.1 ([53a0920](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/53a092068a508368274b2e6af08f62e74eac77e4))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.4.2 ([796d5c1](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/796d5c18119d3bcf3a3c75d71be075826f8bccf4))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.4.3 ([fbb790f](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/fbb790f05ec9714fd604dac5da3ba7ea8457c5ad))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.4.4 ([baef0d9](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/baef0d909839a99ae8a6fbd21c4f0e3959188920))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.4.5 ([f5b635c](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/f5b635cbfa8e9aa1b312c5c053798e3673534732))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.4.6 ([9b94bb2](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/9b94bb2973044e6a611dc6496bb4029afe6cf4fa))

## [0.1.22](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/compare/0.1.21...0.1.22) (2023-12-21)


### Dependency updates

* **core-deps:** update kotlin monorepo to v1.9.22 ([d4075ac](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d4075acc09dbdc02fcecd3f0ae7c4f6efb59a6e9))
* **deps:** update dependency gradle to v8.5 ([df64164](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/df6416428739e77d77c16fada574ca09d58c060b))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.78 ([e80f8e2](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/e80f8e2bfc89523a5739f13eb4d62c363f0eec61))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.79 ([afebc4c](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/afebc4cdd3ec20b45f42cbe41e8b21b498496f0d))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.80 ([072b699](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/072b699ff09a16ecdefa67da5caa2c4fdfc138d8))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.81 ([be8af86](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/be8af8602f65723ee72ac8ac524aea7d4a471c25))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.82 ([0f354a0](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/0f354a083b35ae325f25f708d250110b3c5253fe))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.83 ([7b0d250](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/7b0d25072ba97d4ea5c20e6be8c6d1aee288f87b))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.84 ([03a78f2](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/03a78f22c19a36a1993a4987b9e6ba2036243be8))
* **deps:** update plugin com.gradle.enterprise to v3.16 ([bde43e2](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/bde43e20a032d87c8c852c483daf9fce97d3d531))
* **deps:** update plugin com.gradle.enterprise to v3.16.1 ([c494674](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/c49467411a18bba455bfea0a8b9378c7e939d952))
* **deps:** update plugin gitsemver to v2.0.3 ([51635db](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/51635dbd30ff9ad0377a12d1c9b71f73a12d5c0d))
* **deps:** update plugin gitsemver to v2.0.4 ([bd78bdd](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/bd78bddb98740f9904fc96066c4d6668e7196d3d))
* **deps:** update plugin kotlin-qa to v0.54.1 ([fdd93d1](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/fdd93d1aae865cdcd6e74f8558d660702e28e87d))
* **deps:** update plugin kotlin-qa to v0.55.1 ([c5359b3](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/c5359b35baca8f62fdb8048233d31d71cd5f2db1))
* **deps:** update plugin kotlin-qa to v0.55.2 ([32a3e30](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/32a3e300401aa4b38973ee50ba7e7dfb427057c6))
* **deps:** update plugin kotlin-qa to v0.56.0 ([f9188b0](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/f9188b0c508d1769bc02306d4f2f1dba83f1b16a))
* **deps:** update plugin kotlin-qa to v0.57.0 ([bcad03e](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/bcad03e1b7d5313db816ada2f35b6f27fbcaa1bb))
* **deps:** update plugin multijvmtesting to v0.5.7 ([811d04a](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/811d04a95a99a4bf5b268e0ee37040a199f8a78b))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v1.1.15 ([88ea3c4](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/88ea3c47079597d658091b4035b4411df834d791))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v1.1.16 ([a471fe9](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/a471fe98dcd00791ca63654a14ca25c35d67d437))
* **deps:** update plugin publishoncentral to v5.0.20 ([b48b9af](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b48b9af4eef263f0e5e60a10daa9208c57b78498))


### Build and continuous integration

* **deps:** update actions/setup-node action to v4.0.1 ([02fa7f0](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/02fa7f0791de72145c015fedff88f5d683b246b2))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.2.12 ([41c202d](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/41c202d0f27762e83d96a38f70976aee7e309f1e))

## [0.1.21](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/compare/0.1.20...0.1.21) (2023-11-23)


### Dependency updates

* **core-deps:** update dependency org.jetbrains.kotlin.multiplatform to v1.9.21 ([33c4c5d](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/33c4c5d3e0bbc92d897547b442d633287e61ab0f))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.74 ([33adc4f](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/33adc4ffb7d2fab847c6b6bbf8223d3f6ec04525))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.75 ([bb11047](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/bb11047401d603e452cc332ddce0b2239034f55a))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.76 ([bbf5bf5](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/bbf5bf5ef05eaa47fec4cd0ebe0e5d03b21b8fbb))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.77 ([e6cfd30](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/e6cfd3073eb89d04371ccc3b7575740a4b935d14))
* **deps:** update node.js to 20.10 ([284815a](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/284815ad8d7505d02e327cc01aacc544a4a31067))
* **deps:** update plugin gitsemver to v2.0.2 ([389d645](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/389d64587c034b6ec117751b3cf79d791710a5a8))
* **deps:** update plugin publishoncentral to v5.0.19 ([1fcf02e](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/1fcf02e8c82a1e8cd2613e53ffc0b5527f1e4a0a))

## [0.1.20](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/compare/0.1.19...0.1.20) (2023-11-09)


### Dependency updates

* **core-deps:** update kotlin monorepo to v1.9.20 (patch) ([#346](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/issues/346)) ([c3bb7e9](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/c3bb7e94e1ec2120de15c4fb9b792b468f443cd4))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.71 ([cf7b6d0](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/cf7b6d0ffdf5ddfacbf8c1833f5f408aa8ea0210))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.72 ([55f9cea](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/55f9cea3fb56100edecb42825f184a84a749a970))
* **deps:** update plugin kotlin-qa to v0.54.0 ([8aba2d7](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/8aba2d7ede5e71ba7ef9f19eb58e4fb05910b628))


### Build and continuous integration

* stop the gradle daemon on windows before deploying to prevent `The process cannot access the file because it is being used by another process` ([#358](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/issues/358)) ([b2c7e8d](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b2c7e8de066830b78df341145f1167a00fecdfe7))

## [0.1.19](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/compare/0.1.18...0.1.19) (2023-11-06)


### Dependency updates

* **deps:** update dependency io.kotest.multiplatform to v5.8.0 ([4f525db](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/4f525db2749ae5e85a7f87a45c8c4c6dbdad912b))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.69 ([ac28331](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/ac28331219657f3dda8e6636e8e94bdab12e846f))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.70 ([873be72](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/873be72d106c72e36af3bd76b6b1ff008fec4f6f))
* **deps:** update node.js to 20.9 ([cd64b7b](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/cd64b7bd9eaac965599d1f344944821e0aee9caa))
* **deps:** update node.js to v20 ([a51e5ec](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/a51e5ec23a8ea204712db8aaa46d1356574407af))
* **deps:** update plugin gitsemver to v1.1.11 ([9890d48](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/9890d48766057d46844af206cecc8ad4a364955b))
* **deps:** update plugin gitsemver to v1.1.12 ([1771143](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/1771143d0d1cd34b9eaf942f856850f9713cc9c2))
* **deps:** update plugin gitsemver to v1.1.14 ([cbcffe8](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/cbcffe8546b93045d45b9dad419e0d5e50458056))
* **deps:** update plugin gitsemver to v1.1.15 ([2674974](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/267497496a05151a8fb1745f872a4dffe1479b79))
* **deps:** update plugin gitsemver to v2 ([77e6854](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/77e68543ccec12f230e4607f3b3da8720e9b7246))
* **deps:** update plugin gitsemver to v2.0.1 ([b82335d](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b82335de0cd7b5efc7db5450fc8f1d1bf56975d3))
* **deps:** update plugin multijvmtesting to v0.5.6 ([e2ad619](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/e2ad619f82426bb12cf7aa4a9d2ec025c898b94b))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v1.1.11 ([5ab34cd](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/5ab34cd7e9e7b08795c8685d97d3363954eaee6e))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v1.1.13 ([d65f2e5](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d65f2e5d362276bcf799305f6967951ecbf87bba))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v1.1.14 ([2ce55be](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/2ce55be0ddd48c260bd1072706fd1fe9a40846a9))
* **deps:** update plugin publishoncentral to v5.0.16 ([5138041](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/51380410b8c40744f08e5c08a447480c7ee3a7df))
* **deps:** update plugin publishoncentral to v5.0.17 ([4f1201e](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/4f1201e4227f2d605fe3221661d54eee4119bed4))
* **deps:** update plugin publishoncentral to v5.0.18 ([65ddf67](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/65ddf6778b463172543db31152a1d69d233667eb))


### Documentation

* **deps:** update plugin kotlin-qa to v0.31.0 and update missing documentation ([#116](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/issues/116)) ([29bc6f6](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/29bc6f6a4c0a8b348a3ed42d357529d2d87250e9))


### Build and continuous integration

* **deps:** update actions/checkout action to v4.1.1 ([3c8a73f](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/3c8a73fa22a37d394fd86a34e5e7c5e3c120391b))
* **deps:** update actions/setup-node action to v4 ([715337a](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/715337a240111a181fcd23d90d41756324a7c990))
* **deps:** update danysk/action-checkout action to v0.2.14 ([d70c7e7](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d70c7e7c0e7e980a910fa66d4f653938f16c7f68))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.2.11 ([18e00a5](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/18e00a5da47db60ce0eed707f2b4f2cf866b1793))
* disable the fail-fast on matrix jobs ([98f88e3](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/98f88e31d397d05516f5723cc82d1bbcf783d2da))

## [0.1.18](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/compare/0.1.17...0.1.18) (2023-10-16)


### Dependency updates

* **deps:** update dependency gradle to v8.4 ([af4eb9f](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/af4eb9fb31744e35086b57bb25bed85d2778abca))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.49 ([aeaf53f](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/aeaf53fa067f8007a7df77c96a08ab641e9e02b4))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.50 ([cf36ff1](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/cf36ff135a1eb9f992ea23a5724ebdcaa8b0ec5a))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.51 ([29396ee](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/29396ee32aeb520dde093cb647285efd9606acc5))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.52 ([e5345bc](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/e5345bccf198b4113c59f3c29d171fcf1202a0fe))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.53 ([b1101bd](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b1101bd9d216f8bc2aa938c865ea863ebe400a2d))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.54 ([a003dc0](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/a003dc0b84c63baa6ac5e4952ce57e04539b1092))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.55 ([a59d387](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/a59d3871ec811f9b8d1c4b922c2a5be38d227ff9))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.56 ([4c320ef](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/4c320ef011905a57cfd1465d410104204b4802f6))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.58 ([e52c9b3](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/e52c9b3b036e6ba259fbbb205ae595bb26cbaf84))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.59 ([c4370e3](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/c4370e32baa146c953038288c4067dd624afbbb4))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.60 ([44eb36d](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/44eb36d954849c2e1bb2c0381e2c838edf924982))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.61 ([1237c97](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/1237c97750cbe53417146d9375ee0a1ee5af0142))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.62 ([caec902](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/caec9021956f5495c6dfacdf907c9b2ef530ec46))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.63 ([df7375c](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/df7375cfb0cb75922a15d060046b6dab3e907d79))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.64 ([d391cef](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d391cef0fea78ad662e9de23fd6669d02543cd89))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.65 ([013e180](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/013e1806e8e9743f4c953f328f20d3466dff11b5))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.66 ([d0575b4](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d0575b4ea6e64c6f855b6f08ee623245201cc346))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.67 ([c64c705](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/c64c705ae1eb667317fc45620da8a4e23d373378))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.68 ([aedfdcc](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/aedfdcc5e812ad9ec5537d6a418e6692087f8008))
* **deps:** update kotest to v5.7.0 ([1ae8be7](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/1ae8be75eb88bc0c289f3c43dc9a178ebc3f21c1))
* **deps:** update kotest to v5.7.1 ([6d162a8](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/6d162a86642f215254a8f4395cc346b2358f28ba))
* **deps:** update kotest to v5.7.2 ([ddf2602](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/ddf2602c80db75e9896dec69d88e1408fcfb3af1))
* **deps:** update node.js to 18.18 ([b42e321](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b42e3215308e113128008152721bcb60e1f43997))
* **deps:** update plugin com.gradle.enterprise to v3.15 ([c425e59](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/c425e599afbaaf7aa9fc574cb030a1ec7c288cad))
* **deps:** update plugin com.gradle.enterprise to v3.15.1 ([096f014](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/096f01410cc4200ef6147fc55268dcbc58e15392))
* **deps:** update plugin multijvmtesting to v0.5.5 ([8a6bdc3](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/8a6bdc3ea1f4757d6720f7747a91606aa7bd9d41))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v1.1.10 ([52bb090](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/52bb090a9ef771e9fc8ddb5b93762e0b1d1e40a9))
* **deps:** update plugin publishoncentral to v5.0.13 ([f15cd89](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/f15cd892e49dabf8faf6319a5d3da2299001eab7))
* **deps:** update plugin publishoncentral to v5.0.14 ([5672236](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/5672236a524aeb2cbc81ca3d3a7e1b0415b20026))
* **deps:** update plugin publishoncentral to v5.0.15 ([ae4e37d](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/ae4e37d9bb69117fc45c633a96487806dc9a4206))


### Documentation

* **deps:** update plugin dokka to v1.9.10 ([f2b452f](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/f2b452fa4cdbf705a3965c543a414c63915ad0fd))


### Build and continuous integration

* **deps:** update actions/checkout action to v4 ([5e90c68](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/5e90c68e6aa371c10132339da8e1a22d75739a5a))
* **deps:** update actions/checkout action to v4.1.0 ([c901140](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/c901140b2c392070de41aca3fca1a27aebef8ebb))
* **deps:** update danysk/action-checkout action to v0.2.12 ([a869a52](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/a869a52fa73614bf8f3455acba81b1018f9132b6))
* **deps:** update danysk/action-checkout action to v0.2.13 ([b2244bf](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b2244bf12e72b4055cb53b715b2a6fef6974c6c5))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.2.10 ([415ec0c](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/415ec0c1ca54f4d8f0a8a8fcd9ea2fb2c2817fe3))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.2.9 ([3bb9ddf](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/3bb9ddf1b61b0c5d0263022adc551b6e94edf607))

## [0.1.17](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/compare/0.1.16...0.1.17) (2023-08-31)


### Build and continuous integration

* **deps:** update actions/checkout action to v3.6.0 ([b95db0f](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b95db0f3efd0f367139b9c2bba346c9b60e61352))
* **deps:** update danysk/action-checkout action to v0.2.11 ([95e3e9c](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/95e3e9ca8c3a8210eaf69b46fcc5c5070dae8a56))


### Dependency updates

* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.44 ([a02f6da](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/a02f6da0e39afbf2f2b3f66766cb33eab521f6b3))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.45 ([9882f44](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/9882f44a72728a1acc6f75bee3ece8090803934e))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.46 ([c4763b3](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/c4763b37dc31f1dcbb0de7557e6054c2ff49dd3d))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.47 ([f234854](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/f2348541d38c2cbba5fb2d1322e53a3a35f53e7c))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.48 ([eb5fcbf](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/eb5fcbf24030c0fa902f478281188443f3954a17))
* **deps:** update plugin publishoncentral to v5.0.12 ([10c69a6](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/10c69a6ca29fddf563f27f10bbc7d9ded7b35f91))


### Documentation

* **deps:** update plugin dokka to v1.9.0 ([553797c](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/553797c022fe56dbfafc6fb23d70d5e390d33dda))

## [0.1.16](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/compare/0.1.15...0.1.16) (2023-08-23)


### Build and continuous integration

* **deps:** update actions/setup-node action to v3.8.0 ([2c2647d](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/2c2647d876921d78d8267cdb9521a5ebada30a95))
* **deps:** update actions/setup-node action to v3.8.1 ([fccac80](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/fccac800b88474a14a0aa8649387e8416ef269f2))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.2.7 ([1ca89d5](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/1ca89d545350ace32c48f663a243388fef3aff1c))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.2.8 ([88f6639](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/88f6639b8f5b3f06b19063e38959269fec2b0b13))


### Dependency updates

* **core-deps:** update kotlin monorepo to v1.9.10 ([dae9a37](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/dae9a37ad785f9e85e902fde4013d2ec9ab65aad))
* **deps:** update dependency gradle to v8.2.1 ([3239bc1](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/3239bc1b99c091b5b28fb195c88532dd37ba3e90))
* **deps:** update dependency gradle to v8.3 ([667d39e](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/667d39e83626ec2f6a5f8801d345c163ec3d6d32))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.40 ([045496c](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/045496c5e7ab745ab16063d8c3fb3ed103a94d88))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.41 ([fc653e8](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/fc653e8a6bd1d466454cccc77b9b1d11ad7fa6e6))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.42 ([f3e807a](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/f3e807a2cc630a365ef8792c86bd672352b977d6))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.43 ([e50ff2b](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/e50ff2b7abfb266f2a3db518f60b48511fcced5a))
* **deps:** update node.js to 18.17 ([e49ef24](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/e49ef24a2ce062ff9ee07536ccb4665a3ab9e33c))
* **deps:** update plugin com.gradle.enterprise to v3.14 ([5f43fdd](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/5f43fddc3b22c707fdf13b47b70d0743d661a2cd))
* **deps:** update plugin com.gradle.enterprise to v3.14.1 ([c880f9b](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/c880f9b6e13ca3958bc605b54ad54c52e60d4129))
* **deps:** update plugin multijvmtesting to v0.5.4 ([1064c0b](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/1064c0bb12c11af24215dcf3753b88dc0a448dfb))
* **deps:** update plugin npm-publish to v3.4.0 ([618877d](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/618877d94228d6e9aa6a91d64de5b72631a60679))
* **deps:** update plugin npm-publish to v3.4.1 ([6095c60](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/6095c60e432f3e8c730e156d175320ee94d49f53))
* **deps:** update plugin org.gradle.toolchains.foojay-resolver-convention to v0.6.0 ([701d9a3](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/701d9a3595561a0193442dd92f64af65cd327c69))
* **deps:** update plugin org.gradle.toolchains.foojay-resolver-convention to v0.7.0 ([45f6aaa](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/45f6aaac54105e4a893a94d182bcd9e44a92df12))
* **deps:** update plugin publishoncentral to v5.0.10 ([82b4051](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/82b40513fc5196d5df185d68edee50ecd57bd95c))
* **deps:** update plugin publishoncentral to v5.0.11 ([c135545](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/c135545e8b707d59d2372176281c85a85189f6a9))

## [0.1.15](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/compare/0.1.14...0.1.15) (2023-07-06)


### Build and continuous integration

* **deps:** update actions/checkout action to v3.5.3 ([13bb536](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/13bb536f8be32c72389c8f32d825d2f13ed72a26))
* **deps:** update actions/setup-node action to v3.7.0 ([2b34e79](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/2b34e7916f6d7629880f795750ec25f151f02109))
* **deps:** update danysk/action-checkout action to v0.2.10 ([f2f3c79](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/f2f3c79d4079e93bfa6d59d5b1bf85efbe6d6504))


### Dependency updates

* **core-deps:** update kotlin monorepo to v1.9.0 ([34b2476](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/34b2476fc04efa069b448f4e08c76ba05759ccf3))
* **deps:** update dependency gradle to v8.2 ([c5678b2](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/c5678b250a88a4fec000ea23205c77b0ae2be240))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.32 ([e3cc7e5](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/e3cc7e57cfa913010382616ea16d1c63e98b6449))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.33 ([ec9320f](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/ec9320f020a2d9761f8858d129eb755df8b8397a))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.35 ([683a09b](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/683a09b255e7b6ac66d65acfc2ff8a83f850cebe))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.36 ([0bb3014](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/0bb30143c257575a366180608563d5da506b45ff))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.37 ([e77b113](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/e77b1134a5beb8160a3a34de68a60e113ec72394))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.38 ([e16f733](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/e16f733ec70ba09874e551b3953d99ea65eb4eaa))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.39 ([edd577d](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/edd577d9015d117aebdf192b5ce269ed83d77a2a))
* **deps:** update plugin com.gradle.enterprise to v3.13.4 ([4f45889](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/4f458898fdb3b2ad892542e9b5f3bd8baac4b384))
* **deps:** update plugin multijvmtesting to v0.5.3 ([d7a5920](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d7a59205fbd28d83079871883aa2f3bdc72787bb))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v1.1.9 ([1f08390](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/1f08390365d5d016683dafa410de1e5db1fae170))
* **deps:** update plugin publishoncentral to v5.0.6 ([f3b2d56](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/f3b2d5627ffe657d7922e272295161aad97219ec))
* **deps:** update plugin publishoncentral to v5.0.7 ([3fbd489](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/3fbd48993891c06ab18306744cb344405794d5d2))
* **deps:** update plugin publishoncentral to v5.0.8 ([1a1bf3a](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/1a1bf3adec0a1a9ed96f0ec7d2a5da72ea97db7e))
* **deps:** update plugin publishoncentral to v5.0.9 ([4ea6fd0](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/4ea6fd0e926732b2db4025a8e4b427a62a788f16))

## [0.1.14](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/compare/0.1.13...0.1.14) (2023-06-07)


### Dependency updates

* **core-deps:** update kotlin monorepo to v1.8.22 ([e8e9abc](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/e8e9abc347a7141865f9cba6e398daf27574368d))
* **deps:** update plugin gitsemver to v1.1.10 ([55822c1](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/55822c14d54942465d4d4ce156057a9fe2f0c5f8))
* **deps:** update plugin multijvmtesting to v0.5.2 ([6112058](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/61120582b5caf85e8e8367c7576eecb717bd3c37))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v1.1.8 ([92128a8](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/92128a800e7996e008bdc50cafc333622bd3804e))

## [0.1.13](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/compare/0.1.12...0.1.13) (2023-06-05)


### Build and continuous integration

* **deps:** update danysk/build-check-deploy-gradle-action action to v2.2.5 ([26a784e](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/26a784e1ab16cf46db679a662512b5d5da88c5a3))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.2.6 ([5f85a37](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/5f85a3742b41700f33db25974cf216698748c67a))


### Dependency updates

* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.26 ([b276341](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b27634196669b7467f9e4d66b6c25944cf47ef59))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.27 ([cf67724](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/cf677245cfa3d2cf6c946fd1cc6deb51ab04aa19))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.28 ([b88273e](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b88273e218f04a150f2a1cbb10395b13080c98ff))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.29 ([874118e](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/874118e1007b15c5fef98fa11b00f527b1bcaf3a))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.30 ([9c8b1ac](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/9c8b1acb295f1c94fcab8f5022056a562231babf))
* **deps:** update kotest to v5.6.2 ([a59cffe](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/a59cffe606e1a0d37e0a713d2a06cab86b421ff0))
* **deps:** update plugin com.gradle.enterprise to v3.13.1 ([a9d60e7](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/a9d60e7a8991c7e42f3218cb463306fd89e767e8))
* **deps:** update plugin com.gradle.enterprise to v3.13.2 ([eb9d0f2](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/eb9d0f2a3930badefbf5d9f2b52b02ddef1d74f1))
* **deps:** update plugin com.gradle.enterprise to v3.13.3 ([7af65cb](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/7af65cbfdf5b1389435175c1d817c04d9e99c0bc))
* **deps:** update plugin multijvmtesting to v0.5.0 ([56bc94a](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/56bc94a491ea440318e2954513d76165f4857230))
* **deps:** update plugin multijvmtesting to v0.5.1 ([d1a37ff](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d1a37ffd501640b45eae7bbebd9fd7f5a697b56b))
* **deps:** update plugin npm-publish to v3.3.0 ([c3867b8](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/c3867b861968848ba5485a7d1e7a578f27b538c3))
* **deps:** update plugin npm-publish to v3.3.1 ([12b642d](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/12b642ddee269282e79f5a2d68464363b55889db))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v1.1.7 ([7ec84ed](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/7ec84ed82f0cae614925740b61c44bdb3e261818))
* **deps:** update plugin publishoncentral to v5.0.5 ([b2281bc](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b2281bcdbea1c8cc5526921776366c59ee2c23bd))


### Documentation

* **deps:** update plugin dokka to v1.8.20 ([df55ba1](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/df55ba17de1a4a3188298293155324a02f7cee8a))

## [0.1.12](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/compare/0.1.11...0.1.12) (2023-04-25)


### Build and continuous integration

* **deps:** update danysk/build-check-deploy-gradle-action action to v2.2.4 ([5f6eedc](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/5f6eedcdc45edcfac779f8887bd50e30340dbdcb))


### Dependency updates

* **core-deps:** update kotlin monorepo to v1.8.21 ([373e9db](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/373e9db243bd90f07a5c31c278d1268d10163411))
* **deps:** update dependency gradle to v8.1.1 ([7172cde](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/7172cded20341115a7b7bd6286ce956372145698))
* **deps:** update kotest to v5.6.1 ([cbda8a1](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/cbda8a1ba201ba7e3b45b2292319ca7681ff820a))
* **deps:** update plugin gitsemver to v1.1.8 ([363bd8a](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/363bd8aa7bbd6df8c6233506be9ac2f600e1a89c))
* **deps:** update plugin gitsemver to v1.1.9 ([f029f86](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/f029f86dd2687fcbde0cf63b60c93f613f49c2cb))
* **deps:** update plugin multijvmtesting to v0.4.21 ([acd68e5](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/acd68e538b8e0a27a2a24999dee13b989cbc5ff7))
* **deps:** update plugin multijvmtesting to v0.4.22 ([30d2a9c](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/30d2a9c1a1f514602650d8a566f08a0f0c0a07b1))
* **deps:** update plugin multijvmtesting to v0.4.23 ([135e283](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/135e283fcb4a52f13f5de9b6200b74ef745994ba))
* **deps:** update plugin org.gradle.toolchains.foojay-resolver-convention to v0.5.0 ([b9a2954](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b9a2954290e5be36f54ceee576f2054fb0182a64))
* **deps:** update plugin publishoncentral to v5.0.1 ([91d8a2f](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/91d8a2f43191366ab1c81e3d9dd44fdb8c7c9c6a))
* **deps:** update plugin publishoncentral to v5.0.2 ([7e34da6](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/7e34da618d69cf111a46ab4cc5a3dcb945a27717))
* **deps:** update plugin publishoncentral to v5.0.3 ([432dde8](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/432dde80992e284ee564db8a47ad0dd2b21a6aed))
* **deps:** update plugin publishoncentral to v5.0.4 ([c834ec2](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/c834ec27e6c0bb720e613977de3f976b48455c44))

## [0.1.11](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/compare/0.1.10...0.1.11) (2023-04-18)


### Build and continuous integration

* **deps:** update actions/checkout action to v3.4.0 ([7208d19](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/7208d196636d70e6d9c67f1eb33d68fff617e9ea))
* **deps:** update actions/checkout action to v3.5.0 ([35908c1](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/35908c1824384fcdec441a07f7db90e315d709ce))
* **deps:** update actions/checkout action to v3.5.1 ([acbc70e](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/acbc70e17ba2f8e8382a093240f74631d7aa2025))
* **deps:** update actions/checkout action to v3.5.2 ([a178ab0](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/a178ab069fa4105835cc9cf1c96d00ab9b837dbf))
* **deps:** update danysk/action-checkout action to v0.2.6 ([fb99e08](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/fb99e081d366a1ab05aac9c0f82e7cbdf0b817f9))
* **deps:** update danysk/action-checkout action to v0.2.7 ([92c6540](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/92c6540f1ada0e47944cd5d4c4360bda638f2b34))
* **deps:** update danysk/action-checkout action to v0.2.8 ([504c2c4](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/504c2c42ca3f29d8c2153f313f7b9aa9ad917341))
* **deps:** update danysk/action-checkout action to v0.2.9 ([e3db564](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/e3db564a65c9f5444f96e02e5759a50a40c7d88f))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.2.1 ([db7b29a](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/db7b29acc385403a889b09dceba61aac811a0b4a))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.2.1 ([c63d5fc](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/c63d5fccfa7883b5c394ebe366fd34c3c0ec97ea))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.2.2 ([ccb5666](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/ccb56663bbfac855029f30a1b034800277b0b20c))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.2.3 ([eb4e955](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/eb4e955bd38dd065ef74e84844a66c056b3ccbd8))
* fix the concurrency issues with the Central repo staging creation ([4229e1a](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/4229e1afc829cfbf70229e041a1033f13933d7bc))
* **mergify:** disable auto-rebasing due to Mergifyio/mergify[#5074](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/issues/5074) ([49f38cc](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/49f38cc2e275fdb50a9e2fa8b304f425ec0c5627))


### Dependency updates

* **core-deps:** update kotlin monorepo to v1.8.20 ([607f695](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/607f6953a0b9901cc8e7fb92c02ed38c7d9dff5c))
* **deps:** update dependency gradle to v8.1 ([e3606a6](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/e3606a6ca786f264b0f02892022546ed6ad49407))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.17 ([f97951f](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/f97951fa43ac293b23991865f711e99476d29ef9))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.19 ([c201d4e](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/c201d4e94471e57bb2f2638956b7c3947b291e2b))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.20 ([35db026](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/35db0261dc6756d97a1e9ae5c7303d99505fc78e))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.21 ([8cb5d8d](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/8cb5d8d691a6b6e4aac23c0ef7c81f607e41d503))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.22 ([d145ef0](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d145ef093ce8ef28f26e9beba45d866b6f172c79))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.23 ([bea8f30](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/bea8f30a1a3bc84135548a483631b72ac8f4a83b))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.24 ([bc3638f](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/bc3638fd25a36844be0c4826e93b9e3b7a07b258))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.25 ([26fe037](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/26fe037d97cf3f371f828477547771e454bd278c))
* **deps:** update node.js to 18.16 ([1f69152](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/1f691529e292063ad8779b6571ad81df4d8a5f7c))
* **deps:** update plugin com.gradle.enterprise to v3.12.5 ([ad8494c](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/ad8494ce37b3042e4b6560468f5adddaa768a078))
* **deps:** update plugin com.gradle.enterprise to v3.12.6 ([5f359e7](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/5f359e7a01c57a64860f9884711413bb546b31b3))
* **deps:** update plugin com.gradle.enterprise to v3.13 ([22bf0ac](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/22bf0ac2c3cf5ff6c0e78515180c5f835778808c))
* **deps:** update plugin gitsemver to v1.1.5 ([edaeba0](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/edaeba0a8a0263796eae3ec57d717bde614dea25))
* **deps:** update plugin gitsemver to v1.1.6 ([197cd0f](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/197cd0f87a3d783052c753be28b0f898e652c9fb))
* **deps:** update plugin gitsemver to v1.1.7 ([30fd936](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/30fd93630b543a6779fa053f590d0214959edac7))
* **deps:** update plugin multijvmtesting to v0.4.20 ([8bb3365](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/8bb3365c3be1888197772d1c464b2e6e257f3d7c))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v1.1.6 ([eba9609](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/eba9609787b14b389b3846f65d6bccb04cf12451))
* **deps:** update plugin publishoncentral to v4 ([4242351](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/4242351cdade79772bbbd7dd91fd9dd1349c6eb7))
* **deps:** update plugin publishoncentral to v4.0.1 ([18bc4e8](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/18bc4e8340a03c14d3d6bc0c5d006d84e16589ce))
* **deps:** update plugin publishoncentral to v4.1.1 ([d85494d](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d85494d2aea974d8d4444d878135aa13545ff0dc))
* **deps:** update plugin publishoncentral to v5 ([9e86cde](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/9e86cde75ab126505a6d81fa5c59b1d7a361a62d))

## [0.1.10](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/compare/0.1.9...0.1.10) (2023-03-15)


### Bug Fixes

* **ci:** execute command line-by-line ([1e0e7a9](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/1e0e7a9e758eeeb2d11c5e6df4cb2320acc5fc3f))

## [0.1.9](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/compare/0.1.8...0.1.9) (2023-03-15)


### Bug Fixes

* **build:** disable correctly maven metadata generation for excluded target ([faf98d1](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/faf98d121d86d9a1029d4e4da618f407fd019234))
* **ci:** add missing dependency between jobs ([e4416e1](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/e4416e187b88eab1b9b842160f64703dc8335b32))
* compile only host-specific platforms ([1af72a9](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/1af72a9a458d651c5eb6c7a18006c07c582ceb7a))


### Documentation

* **deps:** update plugin dokka to v1.8.10 ([281f5d0](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/281f5d042c803600b8aa32b7e0fde7f6bdfada00))


### General maintenance

* delete old gradle property and suppress warning for ignore disable targets ([bbdb5bc](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/bbdb5bc8f4838601537aa1d7c5d487d7c6d5980f))
* **release:** 0.1.10 [skip ci] ([b551dd1](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b551dd1f8feb3f0575d91dfb45d1f938b12dd845))
* **release:** 0.1.9 [skip ci] ([2754a91](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/2754a913c4f40a6829ccc76e7c0cb396797392df)), closes [#152](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/issues/152)


### Build and continuous integration

* apply `org.gradle.toolchains.foojay-resolver-convention` ([72fec67](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/72fec67ab8096747c65293ac80b77385f69b74a6))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.1.22 ([dc5cce4](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/dc5cce4068ff8ed743c6ff77327545a368b0bf49))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.1.23 ([a8a2d63](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/a8a2d63091e652f967824275c960f42a66b11ad1))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.1.24 ([b5b326f](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b5b326f807e5540dd69a0c0bf8534e7eed1440bb))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.1.25 ([3dfe87c](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/3dfe87c2c4eeda38d95b3e430c965fa61ad20c06))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.1.26 ([044d478](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/044d4786ca2f3ab5d632ba8445b1e287aeb1f6fa))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.2.0 ([1a4e840](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/1a4e84086fbe693f754e79a02901267c39274aef))
* **deps:** update nicolasfara/precompute-semantic-release-version-action action to v1.0.2 ([77a91b9](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/77a91b9c736af141b6c8b5ed3346178438d60058))
* improve staging repo step ([65ecbf7](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/65ecbf7f1674fc88b56487a34752cc38bd996e41))
* release job depends on staging-repo job ([728a1f0](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/728a1f0e130b4d55fecf69c053d2662c14f349f0))
* use multi-stage CI for kt-MP projects ([#152](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/issues/152)) ([7554099](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/75540998ad4785608a05599c780a0316fa6c79df))


### Dependency updates

* **deps:** update dependency gradle to v8 ([175a911](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/175a911d8e9064fa61cc8d69ed19e7ab21402b7d))
* **deps:** update dependency gradle to v8.0.2 ([337dfab](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/337dfab93a9df63aadd77d3fac5ddab05f9cb555))
* **deps:** update node.js to 18.14 ([109801d](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/109801d1e8099de28ec734d176b50897a9d1b7ba))
* **deps:** update node.js to 18.15 ([fafd648](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/fafd6481e4a1d2e6fc1a0a8f18f02579d20632ce))
* **deps:** update plugin com.gradle.enterprise to v3.12.3 ([033d511](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/033d5111845b9c97ed0bafc2158e5f97c194a838))
* **deps:** update plugin com.gradle.enterprise to v3.12.4 ([b774d64](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b774d64eef835974e5064d54645f5584114cab74))
* **deps:** update plugin gitsemver to v1.0.2 ([3b11723](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/3b11723540775f00a4e868f021a8bed71310fc27))
* **deps:** update plugin gitsemver to v1.1.1 ([963db39](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/963db394a34bde13dc13e35a7ec4655029994eee))
* **deps:** update plugin gitsemver to v1.1.4 ([b8aecdd](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b8aecdd34279892e13396e57074e079a6cf6e47b))
* **deps:** update plugin multijvmtesting to v0.4.16 ([d6a89ff](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d6a89ffbace23ac2d66816faf8e37af524b35910))
* **deps:** update plugin multijvmtesting to v0.4.17 ([7ee76a7](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/7ee76a7cbf1dd022b3643ebe49d13e849ff36d9e))
* **deps:** update plugin multijvmtesting to v0.4.19 ([7f169e3](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/7f169e3c7ed9ca01a2ec23f6207418f72caa5e9c))
* **deps:** update plugin npm-publish to v3.2.1 ([d9d123c](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d9d123cf5ff6eb4b88d70bf52b521cf6abe0006a))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v1.1.2 ([71765e2](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/71765e2b5ce1392f6daacaf5732925b95c79e77c))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v1.1.3 ([7023cc5](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/7023cc5fa7b208426c55aabf48d673a97e6b5768))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v1.1.5 ([2661d7a](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/2661d7aef9efd8aad6451f733f22d2611e0a1c19))
* **deps:** update plugin publishoncentral to v2.0.13 ([3608c0f](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/3608c0f3b743c4689b11cef240011f97bb990970))
* **deps:** update plugin publishoncentral to v3 ([80f854b](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/80f854bdcbaa09609fc84f36b8a1e80bb56e2ffc))
* **deps:** update plugin publishoncentral to v3.3.0 ([b08e3f1](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b08e3f15ac87bf182e080fda5f24a90459edf989))
* **deps:** update plugin publishoncentral to v3.3.1 ([bbaebbc](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/bbaebbc067de956c6228154c03e40d7dd5b4cb3f))
* **deps:** update plugin publishoncentral to v3.3.3 ([3173746](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/317374619ee4e75b22c7e3de9ccf506ceddc3376))
* **deps:** update plugin publishoncentral to v3.4.0 ([06d6894](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/06d689415223f389f9adf5b2f4ed8e85d28416a0))

## [0.1.10](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/compare/0.1.9...0.1.10) (2023-03-06)


### Bug Fixes

* compile only host-specific platforms ([1af72a9](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/1af72a9a458d651c5eb6c7a18006c07c582ceb7a))


### General maintenance

* delete old gradle property and suppress warning for ignore disable targets ([bbdb5bc](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/bbdb5bc8f4838601537aa1d7c5d487d7c6d5980f))


### Build and continuous integration

* **deps:** update nicolasfara/precompute-semantic-release-version-action action to v1.0.2 ([77a91b9](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/77a91b9c736af141b6c8b5ed3346178438d60058))
* improve staging repo step ([65ecbf7](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/65ecbf7f1674fc88b56487a34752cc38bd996e41))

## [0.1.9](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/compare/0.1.8...0.1.9) (2023-03-04)


### Build and continuous integration

* apply `org.gradle.toolchains.foojay-resolver-convention` ([72fec67](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/72fec67ab8096747c65293ac80b77385f69b74a6))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.1.22 ([dc5cce4](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/dc5cce4068ff8ed743c6ff77327545a368b0bf49))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.1.23 ([a8a2d63](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/a8a2d63091e652f967824275c960f42a66b11ad1))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.1.24 ([b5b326f](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b5b326f807e5540dd69a0c0bf8534e7eed1440bb))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.1.25 ([3dfe87c](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/3dfe87c2c4eeda38d95b3e430c965fa61ad20c06))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.1.26 ([044d478](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/044d4786ca2f3ab5d632ba8445b1e287aeb1f6fa))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.2.0 ([1a4e840](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/1a4e84086fbe693f754e79a02901267c39274aef))
* use multi-stage CI for kt-MP projects ([#152](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/issues/152)) ([7554099](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/75540998ad4785608a05599c780a0316fa6c79df))


### Documentation

* **deps:** update plugin dokka to v1.8.10 ([281f5d0](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/281f5d042c803600b8aa32b7e0fde7f6bdfada00))


### Dependency updates

* **deps:** update dependency gradle to v8 ([175a911](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/175a911d8e9064fa61cc8d69ed19e7ab21402b7d))
* **deps:** update dependency gradle to v8.0.2 ([337dfab](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/337dfab93a9df63aadd77d3fac5ddab05f9cb555))
* **deps:** update node.js to 18.14 ([109801d](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/109801d1e8099de28ec734d176b50897a9d1b7ba))
* **deps:** update plugin com.gradle.enterprise to v3.12.3 ([033d511](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/033d5111845b9c97ed0bafc2158e5f97c194a838))
* **deps:** update plugin com.gradle.enterprise to v3.12.4 ([b774d64](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b774d64eef835974e5064d54645f5584114cab74))
* **deps:** update plugin gitsemver to v1.0.2 ([3b11723](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/3b11723540775f00a4e868f021a8bed71310fc27))
* **deps:** update plugin gitsemver to v1.1.1 ([963db39](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/963db394a34bde13dc13e35a7ec4655029994eee))
* **deps:** update plugin gitsemver to v1.1.4 ([b8aecdd](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b8aecdd34279892e13396e57074e079a6cf6e47b))
* **deps:** update plugin multijvmtesting to v0.4.16 ([d6a89ff](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d6a89ffbace23ac2d66816faf8e37af524b35910))
* **deps:** update plugin multijvmtesting to v0.4.17 ([7ee76a7](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/7ee76a7cbf1dd022b3643ebe49d13e849ff36d9e))
* **deps:** update plugin multijvmtesting to v0.4.19 ([7f169e3](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/7f169e3c7ed9ca01a2ec23f6207418f72caa5e9c))
* **deps:** update plugin npm-publish to v3.2.1 ([d9d123c](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d9d123cf5ff6eb4b88d70bf52b521cf6abe0006a))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v1.1.2 ([71765e2](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/71765e2b5ce1392f6daacaf5732925b95c79e77c))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v1.1.3 ([7023cc5](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/7023cc5fa7b208426c55aabf48d673a97e6b5768))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v1.1.5 ([2661d7a](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/2661d7aef9efd8aad6451f733f22d2611e0a1c19))
* **deps:** update plugin publishoncentral to v2.0.13 ([3608c0f](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/3608c0f3b743c4689b11cef240011f97bb990970))
* **deps:** update plugin publishoncentral to v3 ([80f854b](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/80f854bdcbaa09609fc84f36b8a1e80bb56e2ffc))
* **deps:** update plugin publishoncentral to v3.3.0 ([b08e3f1](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b08e3f15ac87bf182e080fda5f24a90459edf989))
* **deps:** update plugin publishoncentral to v3.3.1 ([bbaebbc](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/bbaebbc067de956c6228154c03e40d7dd5b4cb3f))
* **deps:** update plugin publishoncentral to v3.3.3 ([3173746](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/317374619ee4e75b22c7e3de9ccf506ceddc3376))

## [0.1.8](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/compare/0.1.7...0.1.8) (2023-02-05)


### Build and continuous integration

* **deps:** update danysk/action-checkout action to v0.2.5 ([53e150f](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/53e150f57799969f9f83673ace24745f8a051654))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.1.21 ([d8021c2](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d8021c2bdb0f4b37b339d95ebbff3067a3c7d60c))
* fix bad output export syntax ([f3cb4e1](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/f3cb4e148158d244efdbf217fd237f2f4ee9038c))
* read the version of npm from the package.json ([a5c7241](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/a5c7241c46a0362649a84fb9b0258037392b5845))


### Dependency updates

* **core-deps:** update kotlin monorepo to v1.8.10 ([608bf9f](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/608bf9f88508e3213fe3e65464bfb0791ac0da1c))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.16 ([77544fa](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/77544fa460e8f31602e20252687ff5622667d4f9))
* **deps:** update node.js to 18.13 ([ae0e43e](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/ae0e43e89ce6e422eabe724d33fdb5c1893919ba))

## [0.1.7](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/compare/0.1.6...0.1.7) (2023-01-05)


### Bug Fixes

* use lightweight tags ([ccb2fbf](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/ccb2fbfaeffd35b9759adc0adb1aeac3a53cfd0c))
* use the correct git-version plugin ([287d3ad](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/287d3ad1a4fa856fc6fb3cdcf83461df4ee99eb4))


### Dependency updates

* **deps:** update plugin npm-publish to v3.2.0 ([0539eb2](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/0539eb2d6a8e76f7aa9dd266fdbaeafe832a166d))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v1.1.1 ([9d98473](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/9d98473ca363f963530a2e42c0f1003b14ed6cfb))


### Build and continuous integration

* **deps:** update actions/checkout action to v3.3.0 ([667cdef](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/667cdeff039188b0bdbcc72ed45a75350b8da779))

## [0.1.6](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/compare/0.1.5...0.1.6) (2023-01-04)


### Build and continuous integration

* **deps:** update danysk/build-check-deploy-gradle-action action to v2.1.20 ([83cdf1b](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/83cdf1b9579fc48eabb7350fd32e72a885c6e149))
* fix broken release (branches could interrupt master) ([cddb47d](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/cddb47d113f4f78a1ea0f76c705ebc8532111de6))


### Dependency updates

* **deps:** drops kotlin-stdlib-reflect ([0736e19](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/0736e191a4433e3f131d85fc8cc990dc45267c21))
* **deps:** update plugin com.gradle.enterprise to v3.11.4 ([5494e01](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/5494e0194ecc4b94e785aa5bb6f5205ac6609735))
* **deps:** update plugin com.gradle.enterprise to v3.12.1 ([a335284](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/a335284d7010241d65c0f860436731f0b20d0534))
* **deps:** update plugin kotlin-qa to v0.25.1 ([3f4ef7d](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/3f4ef7d8312335714fbc550a45bef2ff447bafc6))
* **deps:** update plugin multijvmtesting to v0.4.15 ([8bcf559](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/8bcf55962d4a8f28b892e0b89b463ad0bfeb7857))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v1.0.25 ([ba869eb](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/ba869eba1ba05910f90c9b2c8c0b97cc9a9915a2))
* **deps:** update plugin publishoncentral to v2.0.12 ([b5bb83a](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b5bb83ad577e05114bb3d163ef962294bb8dc20b))
* **deps:** update plugin tasktree to v2.1.1 ([7b2a056](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/7b2a0569cdf47265bab1af962d3a0b1d58fb9e26))


### Documentation

* **deps:** update plugin dokka to v1.7.20 ([fdcb4d4](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/fdcb4d4509e462a57f86960369c73371c1aa9b7e))

## [0.1.5](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/compare/0.1.4...0.1.5) (2023-01-02)


### Bug Fixes

* enable macos for cross-compilation ([3b382d7](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/3b382d7f4315362e72e0ea20d58cc36011cf2d80))


### Dependency updates

* **deps:** cleanup dependencies ([984d72c](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/984d72c44d0bbd26a96ee3ae37992fdb1e7e2150))
* **deps:** update dependency gradle to v7.5.1 ([77b81ba](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/77b81babec431f3b2e35e4eff1d94f40dfb28cb0))
* **deps:** update dependency gradle to v7.6 ([cf53aa0](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/cf53aa0d3078af6c2ad723cb5602ca50ebfecf86))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.10 ([b0ce675](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b0ce675bae35b15a9f4eeff0f27afbea75972eff))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.11 ([cf28bf1](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/cf28bf10cb44ef58726feb50d307bdf5dcc9438e))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.12 ([d9277c5](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d9277c519bf7a9caa377c104db1994a2fd0b9484))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.13 ([fd39e30](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/fd39e3081f8b576aee8e244983f37ae02d9fa221))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.14 ([f366422](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/f366422ccfd56ff84a2e3c8cb7c9f0ae2b827b8a))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.15 ([b4e148c](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b4e148cb49dc2f9f34ab86d0b92a5ffda8b8b90a))
* **deps:** update kotest to v5.4.2 ([071c6a2](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/071c6a289f7bd0ccb35db884c29e5104fac71e1d))
* **deps:** update kotest to v5.5.0 ([326313b](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/326313bcd76de2e0160086104636e955e3bb4ec1))
* **deps:** update kotest to v5.5.1 ([ed7f18c](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/ed7f18c57d06f943f91a79dea4e0a1ae221f9d23))
* **deps:** update kotest to v5.5.2 ([8aa52d1](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/8aa52d1def3f2f08c287f485f034bf0a327205ec))
* **deps:** update kotest to v5.5.3 ([402bbfc](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/402bbfc8a2df9407e30ed752550d630a9ad1ba2e))
* **deps:** update kotest to v5.5.4 ([421bff6](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/421bff68e4d09e18991277773d7a2a6eba7a65eb))
* **deps:** update kotlin monorepo to v1.7.21 ([d78ac7b](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d78ac7beca3ad2ff60635bb140537010e43f1a13))
* **deps:** update kotlin monorepo to v1.7.22 ([d6d3eeb](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d6d3eeb546ea245627204694f527ec7bd1d3689a))
* **deps:** update kotlin monorepo to v1.8.0 ([7ec22b0](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/7ec22b07b162c80ed7d28370f83a3c3ba73819a7))
* **deps:** update kotlin to v1.7.20 ([3b3a063](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/3b3a063cee3a6d2f92915e93a722f8bd31594e3e))
* **deps:** update node.js to 16.17 ([af5244b](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/af5244b83afc847522c9d504ddc7eb095a55c0ec))
* **deps:** update node.js to 16.18 ([27a43a4](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/27a43a4cc0cb5b7baa6d7c6cf7447e7b86c76d26))
* **deps:** update node.js to 18.12 ([10c5e19](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/10c5e199642362de21051ee678fbfaa83469d7c5))
* **deps:** update node.js to v18 ([c6ee33c](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/c6ee33cea4beb749d348d9f36ea1fc7ad53c583c))
* **deps:** update plugin com.gradle.enterprise to v3.11 ([1a2a533](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/1a2a53376741b67fa180344ff1b2d62878962dbd))
* **deps:** update plugin com.gradle.enterprise to v3.11.1 ([f5c2c83](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/f5c2c838305b9a0730f69d22dd453c43d8ac1c1a))
* **deps:** update plugin kotlin-qa to v0.22.2 ([55f1da1](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/55f1da15d268acc24fe383a6dc5df2e139a861e0))
* **deps:** update plugin kotlin-qa to v0.23.0 ([288cd42](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/288cd42eb9ec555c78424c016d87a1ae5566c592))
* **deps:** update plugin kotlin-qa to v0.23.1 ([9f36dd8](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/9f36dd82f9b004e97e0c57dbadbf97f511f55ad0))
* **deps:** update plugin kotlin-qa to v0.23.2 ([3dc5c32](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/3dc5c32c294eaf2f8cbca1968f855f33aeccbeff))
* **deps:** update plugin kotlin-qa to v0.24.0 ([a84d450](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/a84d45096206b93721457c045b18b31b511e0c4b))
* **deps:** update plugin kotlin-qa to v0.25.0 ([c4d4f20](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/c4d4f203f9651db710e46699a34569743fb7dec6))
* **deps:** update plugin npm-publish to v3.0.2 ([103f180](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/103f180a9135ad53c3c9847ac7c0a940c0970876))
* **deps:** update plugin npm-publish to v3.0.3 ([21239a9](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/21239a916f7abe93b532619c2c36158908909b07))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v1.0.19 ([0160d63](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/0160d63f8fe803f46fd36b8cfdb3099010431bac))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v1.0.20 ([0661ca3](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/0661ca3bb3de3d508e4f29ebd993bd7359b05981))
* **deps:** update plugin publishoncentral to v2.0.6 ([3d48014](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/3d4801473d3798a25e08fa6bc59dc0832fb0807c))


### Build and continuous integration

* **deps:** update actions/checkout action to v3.1.0 ([31fe939](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/31fe9391c69ec4bf6c55d656148a11565e16453c))
* **deps:** update actions/checkout action to v3.2.0 ([f117a84](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/f117a84a78e120ba652549491f911b1819d48245))
* **deps:** update danysk/action-checkout action to v0.2.2 ([8eac350](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/8eac350ee9d0cabeb25f60245c220eaee29bc705))
* **deps:** update danysk/action-checkout action to v0.2.3 ([39f3edd](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/39f3eddde279d440b5b6446526ef8cf489745238))
* **deps:** update danysk/action-checkout action to v0.2.4 ([093c0ee](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/093c0ee99162bcfa6ee305b1b262cc3e956bc4cd))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.1.10 ([6855069](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/6855069641bc60158be7379a63cec1849ae8a099))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.1.11 ([b277b2a](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b277b2abe3ffb4fd439e6ecf7029b96cd24104b7))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.1.12 ([aa9ac31](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/aa9ac3101682d9ef70a1cdf876f61c45b5e8314a))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.1.13 ([6778b0f](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/6778b0f3e47555fe6a13e7af4fcfd75bd39a0656))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.1.14 ([f09f8ad](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/f09f8ad2b31656a5f90e7b51b85c7ccea4dcae33))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.1.15 ([5c9bde5](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/5c9bde58cc04eb4aff056049e7f566ba1856093a))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.1.16 ([13a5ba7](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/13a5ba766dd3a8eb8817dc35aaadff11458cab2f))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.1.17 ([d3d29b0](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d3d29b079462aa17a7196b23b1fd4c1f0c845976))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.1.18 ([ef7db0f](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/ef7db0fcad7e0af34fd29155c9e04d6ae6e63250))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.1.19 ([6537cf7](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/6537cf719731136e9edcd093b36caadcf8cfdefa))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.1.3 ([c7888ac](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/c7888ac35bea84503d6db93075574cf81c58f863))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.1.4 ([4196188](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/4196188c674254260d6a041c111e865d0d802457))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.1.5 ([731480e](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/731480ee3b73b974d426aa1e1d23f0d3c40a6655))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.1.6 ([7666500](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/76665002ffbde7fba454abf740db34011c378085))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.1.7 ([0f18030](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/0f18030019d2067b03d3e7f53e91dd44b6fb7ed8))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.1.8 ([1d94d8e](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/1d94d8eda9e384d3732b42706fd52b0cb56b88c9))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.1.9 ([49fab73](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/49fab73f2238cc774241d2c50a08e82d7b8157a8))
* set gradle property on release stage ([9538e74](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/9538e74a2ffde7925d291e40be9a216736f44016))


### General maintenance

* **build:** disable watchos target platform ([af5b3c3](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/af5b3c3bb91ecfd4ba6db1185e355cee4bba44b1))
* **build:** enable ARM and mingwx86 only when gradle property is set on release ([d6485ea](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d6485ea17a260d60b0be8728f654822ab11588bb))
* **build:** enable folder granularity ([1f2bbbd](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/1f2bbbd7f28e20a46576697e6920963ebc53b782))
* **build:** optimize build time enabling only the same target of the runner host ([c131109](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/c131109160e66ef4ceb2895f317e1e6761f4bfcf))
* use extension method instead val and some refactor ([fb059ee](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/fb059eed31cfadf5466117e93eb629d19c1fc622))

## [0.1.4](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/compare/0.1.3...0.1.4) (2022-07-29)


### Bug Fixes

* **build:** make the project name lowercase, as npm does not suppor uppercase anymore ([ea051c8](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/ea051c83beefc69f14b375040836b3d952409926))


### Dependency updates

* **deps:** update plugin multijvmtesting to v0.4.9 ([eff0432](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/eff0432c04562e64613b0d6db108cba8038fea09))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v1.0.18 ([5c8564c](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/5c8564ca1036d5f4ddb9e37b115c1916911aee59))


### Build and continuous integration

* configure mergify ([494a427](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/494a427c9204f37c0550b1c5ec5125e6fed31df2))
* do not run the pipeline on changes to .mergify.yml ([a9fbdb4](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/a9fbdb425edbe268b1ef79417d18462b3c7aeffb))

## [0.1.3](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/compare/0.1.2...0.1.3) (2022-07-28)


### Bug Fixes

* **deps:** update kotest to v5.4.1 ([87b68ea](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/87b68ea3fca4f71f19b449d61b0acb1629dbe449))


### Build and continuous integration

* **deps:** update danysk/build-check-deploy-gradle-action action to v2.1.1 ([d7f0804](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d7f080458ca16786e2f4aecf5bf9a241410213fc))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.1.2 ([aab406d](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/aab406d58aa311090fc72d95f4fbc80084be8a47))
* improve fork detection ([b24c813](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b24c8134928965bd8a8538a317f81588e1f5b62a))


### Dependency updates

* **deps:** update dependency gradle to v7.5 ([ca36e05](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/ca36e05a46090c8007a3a9d7290740c2576ec0fe))
* **deps:** update dependency semantic-release-preconfigured-conventional-commits to v1.1.9 ([00db45a](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/00db45a3ddf410946c5f8bbe4e22b577e9172934))
* **deps:** update kotest to v5.4.0 ([d593397](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d593397beb411ac5bee0eb2eb758b01d9d33894a))
* **deps:** update node.js to 16.16 ([7a486ff](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/7a486ff953565188d4eb9ac036ec011459490920))
* **deps:** update plugin com.gradle.enterprise to v3.10.3 ([48f30b6](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/48f30b6013e7e7402911f19e54b1a36eed07eb78))
* **deps:** update plugin dokka to v1.7.10 ([cc48863](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/cc48863001ab654f176400f6e1527a512f1d83e4))
* **deps:** update plugin kotlin-qa to v0.20.3 ([e5ce941](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/e5ce941aa27164448b6210dadd303f4e9dfb59ba))
* **deps:** update plugin kotlin-qa to v0.20.4 ([b82b34d](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b82b34da3ceb12d1e376e730d94185560549ebbb))
* **deps:** update plugin kotlin-qa to v0.21.0 ([8072171](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/807217107482db4d670bc75514338a701f3a1887))
* **deps:** update plugin kotlin-qa to v0.22.0 ([4509a0a](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/4509a0a0d31bed795d300d2b0c41e8f999084be7))
* **deps:** update plugin kotlin-qa to v0.22.1 ([37080c5](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/37080c5c634e65fcc6454e116fc104792a5a2aaf))
* **deps:** update plugin multijvmtesting to v0.4.6 ([406f8c3](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/406f8c3fa58a8f3c038d99a4cd7aaa474c1fe94e))
* **deps:** update plugin multijvmtesting to v0.4.7 ([c02e1ab](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/c02e1ab8ebe0d14d4cccb2410e418df489e60748))
* **deps:** update plugin multijvmtesting to v0.4.8 ([85b6a76](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/85b6a76ebb3bb860866733289ce74b1a85d18601))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v1.0.14 ([531d91b](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/531d91bb4a939eafa86d30fa7f52e4526b270014))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v1.0.15 ([9735bcd](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/9735bcdc92e4203090e855bbec53209e123f90f9))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v1.0.16 ([6e445e6](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/6e445e619264f6ef2e51c8ccdb54b8a1dec9cdff))
* **deps:** update plugin org.danilopianini.gradle-pre-commit-git-hooks to v1.0.17 ([f92a9fc](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/f92a9fc09d8a05a909770d636f79aa62a3c2a81c))
* **deps:** update plugin publishoncentral to v2.0.3 ([9b9f04d](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/9b9f04d840c37fa022f8c153d9068f3318fcee6f))
* **deps:** update plugin publishoncentral to v2.0.4 ([bb1cd05](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/bb1cd055d589adfee86e5f099cff1bc68ebdcf61))
* **deps:** update plugin publishoncentral to v2.0.5 ([d180f80](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/d180f803ec28c91b074a92030e009fa27d841250))

## [0.1.2](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/compare/0.1.1...0.1.2) (2022-07-07)


### General maintenance

* remove unused import ([5542646](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/5542646c2038778e88e2acfa1b61eb6c405c39fa))


### Build and continuous integration

* create a dispatcher workflow triggering only one CI/CD workflow per update on non-default branches with open PRs ([32b5797](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/32b579733a26f86e54a12389f9ca058c46af7ed5))
* create a dispatcher workflow triggering only one CI/CD workflow per update on non-default branches with open PRs ([3f8610b](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/3f8610b814ae4ffc15e221f9da54dce50d4b9c50))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.0.3 ([158aff0](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/158aff0d38d9cb86dbcf1ad444c6216d54614e92))
* **deps:** update danysk/build-check-deploy-gradle-action action to v2.1.0 ([e722a6b](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/e722a6b97751ea8b06467f9b462ab0ea11390018))
* prepare the system for the to-be-released publish-on-central ([2fcb615](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/2fcb6155eb64cda78e200026ba01b33c9cac224d))
* rename ci-guard.yml into dispatcher.yml ([a91e81b](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/a91e81bfd8ebeba29e9250afa99b35eb84e92ff8))


### Dependency updates

* **core-deps:** update kotlin to v1.7.10 ([2ad36b7](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/2ad36b7f3216a8320bd0d56021381d0a654b4246))
* **deps:** update kotest to v5.3.2 ([a9b9839](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/a9b9839e502a620694e6a2af36a5562267adde92))
* **deps:** update plugin dokka to v1.7.0 ([7b43460](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/7b43460037a3cd2515e1349469cf7ac93260704e))
* **deps:** update plugin multijvmtesting to v0.4.4 ([9f28f6f](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/9f28f6fac6fce6b64b2d59bbfa72b4b0cd89a865))
* **deps:** update plugin multijvmtesting to v0.4.5 ([19a9884](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/19a988474bdd60f9e0cbda64511a599c8301606e))
* **deps:** update plugin npm-publish to v3.0.1 ([1dde5f5](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/1dde5f59a3774481ced645e1d7c02df826d5a2d9))
* **deps:** update plugin publishoncentral to v1.0.2 ([21381f5](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/21381f57a503d5c998e763a58cedcee171ab564a))
* **deps:** update plugin publishoncentral to v2 ([9bcd14e](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/9bcd14e3bd11e63513b71909c7dd8cb916cea86f))
* **deps:** update plugin publishoncentral to v2.0.2 ([1c23551](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/1c235519be076c4854eba4df3d34aed58792ee72))

## [0.1.1](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/compare/0.1.0...0.1.1) (2022-06-17)


### Bug Fixes

* **release:** fix publication on Central ([e11024c](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/e11024c9ba3a48a37cc07124e36d953c4a0743e3))
* **release:** fix the broken name of the repo when deciding whether to run the release ([be8995f](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/be8995fcb6e405b12b77edf3e85d79858456d20d))


### General maintenance

* fix the project long name ([bfde25c](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/bfde25c336b7b4069c73f6a0f76da095fc32a794))


### Dependency updates

* **core-deps:** update kotlin to v1.7.0 ([98d3be9](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/98d3be9d60b3d0c4e3b9e04828f27b5948202d72))
* **deps:** update kotest to v5.3.1 ([08fc96c](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/08fc96c901b60fa026566865df14aad5dc6a80b7))
* **deps:** update plugin kotlin-qa to v0.19.1 ([164a0a0](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/164a0a040523fac1c6fda255b0e2bf2d7674e199))
* **deps:** update plugin multijvmtesting to v0.4.3 ([397ca7a](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/397ca7ab4fccb303402b9e51cfd1703d8e08343e))
* **deps:** update plugin publishoncentral to v0.8.3 ([9bdd4bb](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/9bdd4bbb3ebb2e52f17a9076fbc42a8827b84991))


### Build and continuous integration

* fix the release repo name ([7acfaf3](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/7acfaf336bfd855260b64bc1f68354f559e1e09d))
* ignore dependabot branch builds ([9a28476](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/9a28476454024475bb9c2e1d09a168c5b7c4b2ca))
* update the dry-deploy task ([b18f5e2](https://github.com/DanySK/Template-for-Kotlin-Multiplatform-Projects/commit/b18f5e2f76ea0de15ae2990ae33b3c32f042d8e6))

## [0.1.1](https://github.com/DanySK/Template-for-Kotlin-JVM-Projects/compare/0.1.0...0.1.1) (2022-05-30)


### Build and continuous integration

* '-Xopt-in' is deprecated and will be removed in a future release, use -opt-in instead ([8e338a4](https://github.com/DanySK/Template-for-Kotlin-JVM-Projects/commit/8e338a4b8bb2cc9693a298aa4b7597e44773b464))
* **release:** add the configuration for semantic release ([35a19e3](https://github.com/DanySK/Template-for-Kotlin-JVM-Projects/commit/35a19e3d4672a8514025615d8ffc04e2ff1ee67f))


### Dependency updates

* **core-deps:** update kotlin to v1.6.21 ([abbdbe5](https://github.com/DanySK/Template-for-Kotlin-JVM-Projects/commit/abbdbe5ec0f474f46fb4e18864d1fbee13e90e5e))
* **deps:** update dependency gradle to v7.4.2 ([2b8ceda](https://github.com/DanySK/Template-for-Kotlin-JVM-Projects/commit/2b8cedab9e0d4e528ac0b35fb82c88e765a2ae15))
* **deps:** update kotest to v4.6.4 ([079c1ab](https://github.com/DanySK/Template-for-Kotlin-JVM-Projects/commit/079c1abfb8500309245bb630a411e086a3265e57))
* **deps:** update plugin com.gradle.enterprise to v3.10.1 ([c617f00](https://github.com/DanySK/Template-for-Kotlin-JVM-Projects/commit/c617f004114e944bd37685beb2a792ce2626b9ca))
* **deps:** update plugin com.gradle.enterprise to v3.7.2 ([07bed1d](https://github.com/DanySK/Template-for-Kotlin-JVM-Projects/commit/07bed1d24620ad45543daa17790baa060b5a36b0))
* **deps:** update plugin kotlin-qa to v0.2.2 ([9187421](https://github.com/DanySK/Template-for-Kotlin-JVM-Projects/commit/91874217f1da7633cab0f274f61c72f2b142ddcc))
* **deps:** update plugin publishoncentral to v0.7.19 ([4e811b2](https://github.com/DanySK/Template-for-Kotlin-JVM-Projects/commit/4e811b2236e83710c056ce8cfe176f565f41853c))
