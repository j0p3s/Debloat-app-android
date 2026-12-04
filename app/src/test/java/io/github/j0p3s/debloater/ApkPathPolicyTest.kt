package io.github.j0p3s.debloater

import io.github.j0p3s.debloater.data.PackageRepository
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ApkPathPolicyTest {
    @Test fun acceptsNormalApkPaths() {
        assertTrue(PackageRepository.isSafeApkPath("/data/app/~~abc==/com.example-xyz==/base.apk"))
        assertTrue(PackageRepository.isSafeApkPath("/data/app/~~abc==/com.example-xyz==/split_config.arm64_v8a.apk"))
    }

    @Test fun rejectsQuotesTraversalAndOtherCharacters() {
        assertFalse(PackageRepository.isSafeApkPath("/data/app/x'; rm -rf /; echo '/base.apk"))
        assertFalse(PackageRepository.isSafeApkPath("/data/app/../../etc/passwd.apk"))
        assertFalse(PackageRepository.isSafeApkPath("/data/app/a b/base.apk"))
        assertFalse(PackageRepository.isSafeApkPath("relative/base.apk"))
        assertFalse(PackageRepository.isSafeApkPath("/data/app/base.txt"))
    }
}
