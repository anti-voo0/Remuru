package androidx.camera.camera2.internal.compat.quirk;

import androidx.annotation.o0;
import androidx.camera.core.impl.q2;
import androidx.camera.core.impl.r2;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: DeviceQuirksLoader.java */
/* JADX INFO: loaded from: classes.dex */
public class d {
    private d() {
    }

    @o0
    static List<q2> a(@o0 r2 r2Var) {
        ArrayList arrayList = new ArrayList();
        if (r2Var.d(ImageCapturePixelHDRPlusQuirk.class, ImageCapturePixelHDRPlusQuirk.e())) {
            arrayList.add(new ImageCapturePixelHDRPlusQuirk());
        }
        if (r2Var.d(ExtraCroppingQuirk.class, ExtraCroppingQuirk.g())) {
            arrayList.add(new ExtraCroppingQuirk());
        }
        Nexus4AndroidLTargetAspectRatioQuirk.f();
        if (r2Var.d(Nexus4AndroidLTargetAspectRatioQuirk.class, false)) {
            arrayList.add(new Nexus4AndroidLTargetAspectRatioQuirk());
        }
        if (r2Var.d(ExcludedSupportedSizesQuirk.class, ExcludedSupportedSizesQuirk.s())) {
            arrayList.add(new ExcludedSupportedSizesQuirk());
        }
        if (r2Var.d(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class, CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.e())) {
            arrayList.add(new CrashWhenTakingPhotoWithAutoFlashAEModeQuirk());
        }
        if (r2Var.d(PreviewPixelHDRnetQuirk.class, PreviewPixelHDRnetQuirk.e())) {
            arrayList.add(new PreviewPixelHDRnetQuirk());
        }
        if (r2Var.d(StillCaptureFlashStopRepeatingQuirk.class, StillCaptureFlashStopRepeatingQuirk.e())) {
            arrayList.add(new StillCaptureFlashStopRepeatingQuirk());
        }
        if (r2Var.d(ExtraSupportedSurfaceCombinationsQuirk.class, ExtraSupportedSurfaceCombinationsQuirk.j())) {
            arrayList.add(new ExtraSupportedSurfaceCombinationsQuirk());
        }
        if (r2Var.d(FlashAvailabilityBufferUnderflowQuirk.class, FlashAvailabilityBufferUnderflowQuirk.f())) {
            arrayList.add(new FlashAvailabilityBufferUnderflowQuirk());
        }
        if (r2Var.d(RepeatingStreamConstraintForVideoRecordingQuirk.class, RepeatingStreamConstraintForVideoRecordingQuirk.e())) {
            arrayList.add(new RepeatingStreamConstraintForVideoRecordingQuirk());
        }
        if (r2Var.d(TextureViewIsClosedQuirk.class, false)) {
            arrayList.add(new TextureViewIsClosedQuirk());
        }
        if (r2Var.d(CaptureSessionOnClosedNotCalledQuirk.class, false)) {
            arrayList.add(new CaptureSessionOnClosedNotCalledQuirk());
        }
        if (r2Var.d(TorchIsClosedAfterImageCapturingQuirk.class, TorchIsClosedAfterImageCapturingQuirk.e())) {
            arrayList.add(new TorchIsClosedAfterImageCapturingQuirk());
        }
        if (r2Var.d(ZslDisablerQuirk.class, ZslDisablerQuirk.h())) {
            arrayList.add(new ZslDisablerQuirk());
        }
        if (r2Var.d(ExtraSupportedOutputSizeQuirk.class, ExtraSupportedOutputSizeQuirk.i())) {
            arrayList.add(new ExtraSupportedOutputSizeQuirk());
        }
        if (r2Var.d(InvalidVideoProfilesQuirk.class, InvalidVideoProfilesQuirk.r())) {
            arrayList.add(new InvalidVideoProfilesQuirk());
        }
        if (r2Var.d(Preview3AThreadCrashQuirk.class, Preview3AThreadCrashQuirk.e())) {
            arrayList.add(new Preview3AThreadCrashQuirk());
        }
        if (r2Var.d(SmallDisplaySizeQuirk.class, SmallDisplaySizeQuirk.f())) {
            arrayList.add(new SmallDisplaySizeQuirk());
        }
        if (r2Var.d(CaptureSessionShouldUseMrirQuirk.class, CaptureSessionShouldUseMrirQuirk.e())) {
            arrayList.add(new CaptureSessionShouldUseMrirQuirk());
        }
        return arrayList;
    }
}