# Readest + Anki 划词助手增强版 APK 构建步骤

这个包会自动在云端编译 APK。你不需要懂编程，也不需要安装 Android Studio。

它会构建：

- Readest 官方 main 快照，锁定提交 `67b1641b0b8897c0f18b0574f0e19aee91110c67`（含子模块）
- 加上我们已经做好的改动：系统词典调用 Anki 划词助手时传入“整句 + 目标词”
- 输出一个 **release APK**，体积接近官方版（约 50–80MB），可安装到自己手机测试

---

## 第 1 步：创建 GitHub 仓库

1. 打开 <https://github.com> 并登录。
2. 点右上角 `+` → `New repository`。
3. 仓库名随便填，例如：`readest-ankihelper-arm64`。
4. 建议选 `Public`。
5. 勾选 `Add a README file`。
6. 点 `Create repository`。

---

## 第 2 步：上传这个构建包

1. 解压 `readest-apk-build-kit.zip`。
2. 打开解压后的 `readest-apk-build-kit` 文件夹。
3. 在刚创建的 GitHub 仓库页面，点 `Add file` → `Upload files`。
4. 把文件夹里的这些内容全部拖进去：
   - `.github` 文件夹
   - `modified-files` 文件夹
   - `README-傻瓜化APK构建步骤.md`
5. 注意：不要把最外层的 `readest-apk-build-kit` 文件夹整个拖进去，要拖它里面的内容。
6. 页面底部点 `Commit changes`。

---

## 第 3 步：确认上传成功

上传完成后，在仓库页面确认能看到这两个东西：

```text
.github/workflows/build-android-debug.yml
modified-files/...
```

如果看不到 `.github` 文件夹，说明隐藏文件夹没传上去，需要重新上传 `.github` 文件夹。

---

## 第 4 步：触发云端构建

1. 在仓库页面点顶部的 `Actions` 标签。
2. 如果页面提示 `Enable workflows`，点绿色按钮启用。
3. 左侧选择 `Build Readest AnkiHelper Release APK`。
4. 右侧点 `Run workflow` → 再点绿色的 `Run workflow`。
5. 等待构建完成，通常需要 20～60 分钟。

---

## 第 5 步：下载 APK

1. 构建完成后，进入这次运行的详情页面。
2. 页面底部 `Artifacts` 区域会有一个文件：
   ```text
   readest-ankihelper-release-apk
   ```
3. 点击下载，会得到一个 zip。
4. 解压这个 zip，得到：
   ```text
   readest-ankihelper-release.apk
   ```

---

## 第 6 步：安装到手机

1. 把 APK 传到手机。
2. 在手机上允许安装未知来源应用。
3. 点击 APK 安装。
4. 如果手机上已经装了官方 Readest，可能需要先卸载官方版，因为签名不同，不能直接覆盖。

---

## 第 7 步：验证功能是否正常

1. 打开安装好的 Readest。
2. 进入：`设置` → `语言` → `管理词典` → `系统词典`。
3. 把查询应用设为 `Anki 划词助手`。
4. 打开一本英文书，长按一个生词。
5. 选择系统词典 / Anki 划词助手。
6. 正常结果：助手弹窗里应自动出现整句，并且目标词已被选中。

---

## 常见问题

### 问：Actions 页面没有看到构建脚本？

答：多半是 `.github` 隐藏文件夹没上传成功。回到仓库首页确认是否存在：

```text
.github/workflows/build-android-debug.yml
```

### 问：之前构建报 `module-not-found` 或 `Annotator.tsx`，现在修好了吗？

答：已修好。旧脚本错误地锁定了发布标签 `v0.12.26`，但本地改动基于 2026-12-03 10:50 的 main 提交 `67b1641`。请把仓库里的 `.github/workflows/build-android-debug.yml` 替换成新版，再重新运行。

### 问：为什么之前生成的 APK 有 600MB？

答：旧脚本打的是 debug 包，保留了大量原生库调试符号，也没有启用代码压缩。新版已改为 release 构建，会在云端临时生成一个签名文件并对 release APK 签名，体积应回落到 50–80MB 左右。

### 问：构建失败怎么办？

答：点开失败的那次运行，拉到最下面看红色错误日志。把最后 20 行截图发给我即可。

### 问：为什么不能用官方安装包直接覆盖？

答：这是构建时临时生成的 release 签名 APK，和官方签名不同。Android 不允许不同签名的同包名应用直接覆盖，需先卸载官方版。

### 问：APK 会过期吗？

答：GitHub Artifact 默认保留 14 天，请及时下载到电脑或手机。

### 问：这个 APK 是 arm64 的吗？

答：是的，适合绝大多数现代安卓手机。如果是很老的 32 位设备，需要改构建脚本目标。
