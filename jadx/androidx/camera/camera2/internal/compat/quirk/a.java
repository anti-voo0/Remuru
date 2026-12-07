package androidx.camera.camera2.internal.compat.quirk;

import androidx.annotation.o0;
import androidx.camera.camera2.internal.compat.w;
import androidx.camera.core.impl.r2;
import androidx.camera.core.impl.s2;
import androidx.camera.core.impl.t2;
import androidx.camera.core.j2;
import java.util.ArrayList;

/* JADX INFO: compiled from: CameraQuirks.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3388a = "CameraQuirks";

    private a() {
    }

    @o0
    public static t2 a(@o0 String str, @o0 w wVar) {
        r2 r2VarA = s2.b().a();
        ArrayList arrayList = new ArrayList();
        if (r2VarA.d(AeFpsRangeLegacyQuirk.class, AeFpsRangeLegacyQuirk.g(wVar))) {
            arrayList.add(new AeFpsRangeLegacyQuirk(wVar));
        }
        AspectRatioLegacyApi21Quirk.f(wVar);
        if (r2VarA.d(AspectRatioLegacyApi21Quirk.class, false)) {
            arrayList.add(new AspectRatioLegacyApi21Quirk());
        }
        if (r2VarA.d(JpegHalCorruptImageQuirk.class, JpegHalCorruptImageQuirk.e(wVar))) {
            arrayList.add(new JpegHalCorruptImageQuirk());
        }
        if (r2VarA.d(JpegCaptureDownsizingQuirk.class, JpegCaptureDownsizingQuirk.e(wVar))) {
            arrayList.add(new JpegCaptureDownsizingQuirk());
        }
        if (r2VarA.d(CamcorderProfileResolutionQuirk.class, CamcorderProfileResolutionQuirk.f(wVar))) {
            arrayList.add(new CamcorderProfileResolutionQuirk(wVar));
        }
        if (r2VarA.d(CaptureNoResponseQuirk.class, CaptureNoResponseQuirk.e(wVar))) {
            arrayList.add(new CaptureNoResponseQuirk());
        }
        if (r2VarA.d(LegacyCameraOutputConfigNullPointerQuirk.class, LegacyCameraOutputConfigNullPointerQuirk.e(wVar))) {
            arrayList.add(new LegacyCameraOutputConfigNullPointerQuirk());
        }
        if (r2VarA.d(LegacyCameraSurfaceCleanupQuirk.class, LegacyCameraSurfaceCleanupQuirk.f(wVar))) {
            arrayList.add(new LegacyCameraSurfaceCleanupQuirk());
        }
        if (r2VarA.d(ImageCaptureWashedOutImageQuirk.class, ImageCaptureWashedOutImageQuirk.e(wVar))) {
            arrayList.add(new ImageCaptureWashedOutImageQuirk());
        }
        if (r2VarA.d(CameraNoResponseWhenEnablingFlashQuirk.class, CameraNoResponseWhenEnablingFlashQuirk.e(wVar))) {
            arrayList.add(new CameraNoResponseWhenEnablingFlashQuirk());
        }
        if (r2VarA.d(YuvImageOnePixelShiftQuirk.class, YuvImageOnePixelShiftQuirk.k(wVar))) {
            arrayList.add(new YuvImageOnePixelShiftQuirk());
        }
        if (r2VarA.d(FlashTooSlowQuirk.class, FlashTooSlowQuirk.f(wVar))) {
            arrayList.add(new FlashTooSlowQuirk());
        }
        if (r2VarA.d(AfRegionFlipHorizontallyQuirk.class, AfRegionFlipHorizontallyQuirk.e(wVar))) {
            arrayList.add(new AfRegionFlipHorizontallyQuirk());
        }
        if (r2VarA.d(ConfigureSurfaceToSecondarySessionFailQuirk.class, ConfigureSurfaceToSecondarySessionFailQuirk.e(wVar))) {
            arrayList.add(new ConfigureSurfaceToSecondarySessionFailQuirk());
        }
        if (r2VarA.d(PreviewOrientationIncorrectQuirk.class, PreviewOrientationIncorrectQuirk.e(wVar))) {
            arrayList.add(new PreviewOrientationIncorrectQuirk());
        }
        if (r2VarA.d(CaptureSessionStuckQuirk.class, CaptureSessionStuckQuirk.e(wVar))) {
            arrayList.add(new CaptureSessionStuckQuirk());
        }
        if (r2VarA.d(ImageCaptureFlashNotFireQuirk.class, ImageCaptureFlashNotFireQuirk.e(wVar))) {
            arrayList.add(new ImageCaptureFlashNotFireQuirk());
        }
        if (r2VarA.d(ImageCaptureWithFlashUnderexposureQuirk.class, ImageCaptureWithFlashUnderexposureQuirk.e(wVar))) {
            arrayList.add(new ImageCaptureWithFlashUnderexposureQuirk());
        }
        if (r2VarA.d(ImageCaptureFailWithAutoFlashQuirk.class, ImageCaptureFailWithAutoFlashQuirk.e(wVar))) {
            arrayList.add(new ImageCaptureFailWithAutoFlashQuirk());
        }
        if (r2VarA.d(IncorrectCaptureStateQuirk.class, IncorrectCaptureStateQuirk.e(wVar))) {
            arrayList.add(new IncorrectCaptureStateQuirk());
        }
        if (r2VarA.d(TorchFlashRequiredFor3aUpdateQuirk.class, TorchFlashRequiredFor3aUpdateQuirk.j(wVar))) {
            arrayList.add(new TorchFlashRequiredFor3aUpdateQuirk(wVar));
        }
        if (r2VarA.d(PreviewStretchWhenVideoCaptureIsBoundQuirk.class, PreviewStretchWhenVideoCaptureIsBoundQuirk.k())) {
            arrayList.add(new PreviewStretchWhenVideoCaptureIsBoundQuirk());
        }
        if (r2VarA.d(PreviewDelayWhenVideoCaptureIsBoundQuirk.class, PreviewDelayWhenVideoCaptureIsBoundQuirk.e())) {
            arrayList.add(new PreviewDelayWhenVideoCaptureIsBoundQuirk());
        }
        if (r2VarA.d(ImageCaptureFailedWhenVideoCaptureIsBoundQuirk.class, ImageCaptureFailedWhenVideoCaptureIsBoundQuirk.l())) {
            arrayList.add(new ImageCaptureFailedWhenVideoCaptureIsBoundQuirk());
        }
        if (r2VarA.d(TemporalNoiseQuirk.class, TemporalNoiseQuirk.f(wVar))) {
            arrayList.add(new TemporalNoiseQuirk());
        }
        if (r2VarA.d(ImageCaptureFailedForVideoSnapshotQuirk.class, ImageCaptureFailedForVideoSnapshotQuirk.g())) {
            arrayList.add(new ImageCaptureFailedForVideoSnapshotQuirk());
        }
        if (r2VarA.d(AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk.class, AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk.e())) {
            arrayList.add(new AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk());
        }
        t2 t2Var = new t2(arrayList);
        j2.a("CameraQuirks", "camera2 CameraQuirks = " + t2.e(t2Var));
        return t2Var;
    }
}