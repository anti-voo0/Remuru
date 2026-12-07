package org.webrtc;

import java.util.Arrays;
import java.util.LinkedHashSet;
import org.apache.log4j.Logger;
import org.webrtc.EglBase;

/* JADX INFO: loaded from: classes8.dex */
public class SandVideoDecoderFactory implements VideoDecoderFactory {
    private static final Logger logger = Logger.getLogger("SandVideoDecoderFactory");
    private final VideoDecoderFactory hardwareVideoDecoderFactory;
    private final boolean isHwAcc;
    private final VideoDecoderFactory platformSoftwareVideoDecoderFactory;
    private final VideoDecoderFactory softwareVideoDecoderFactory = new SoftwareVideoDecoderFactory();

    public SandVideoDecoderFactory(boolean z10, @androidx.annotation.q0 EglBase.Context context) {
        this.isHwAcc = z10;
        this.hardwareVideoDecoderFactory = new HardwareVideoDecoderFactory(context);
        this.platformSoftwareVideoDecoderFactory = new PlatformSoftwareVideoDecoderFactory(context);
    }

    @Override // org.webrtc.VideoDecoderFactory
    @androidx.annotation.q0
    public VideoDecoder createDecoder(VideoCodecInfo videoCodecInfo) {
        Logger logger2 = logger;
        StringBuilder sb2 = new StringBuilder("createDecoder: ");
        sb2.append(videoCodecInfo.getName());
        sb2.append(", isHwAcc: ");
        com.sand.airdroid.audio.c.a(sb2, this.isHwAcc, logger2);
        VideoDecoder videoDecoderCreateDecoder = this.softwareVideoDecoderFactory.createDecoder(videoCodecInfo);
        VideoDecoder videoDecoderCreateDecoder2 = this.platformSoftwareVideoDecoderFactory.createDecoder(videoCodecInfo);
        if (!this.isHwAcc) {
            return (videoDecoderCreateDecoder == null || videoDecoderCreateDecoder2 == null) ? videoDecoderCreateDecoder2 != null ? videoDecoderCreateDecoder2 : videoDecoderCreateDecoder : new VideoDecoderFallback(videoDecoderCreateDecoder, videoDecoderCreateDecoder2);
        }
        VideoDecoder videoDecoderCreateDecoder3 = this.hardwareVideoDecoderFactory.createDecoder(videoCodecInfo);
        if (videoDecoderCreateDecoder2 != null) {
            videoDecoderCreateDecoder = videoDecoderCreateDecoder2;
        }
        return (videoDecoderCreateDecoder3 == null || videoDecoderCreateDecoder == null) ? videoDecoderCreateDecoder3 != null ? videoDecoderCreateDecoder3 : videoDecoderCreateDecoder : new VideoDecoderFallback(videoDecoderCreateDecoder, videoDecoderCreateDecoder3);
    }

    @Override // org.webrtc.VideoDecoderFactory
    public VideoCodecInfo[] getSupportedCodecs() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(Arrays.asList(this.softwareVideoDecoderFactory.getSupportedCodecs()));
        linkedHashSet.addAll(Arrays.asList(this.hardwareVideoDecoderFactory.getSupportedCodecs()));
        VideoDecoderFactory videoDecoderFactory = this.platformSoftwareVideoDecoderFactory;
        if (videoDecoderFactory != null) {
            linkedHashSet.addAll(Arrays.asList(videoDecoderFactory.getSupportedCodecs()));
        }
        return (VideoCodecInfo[]) linkedHashSet.toArray(new VideoCodecInfo[linkedHashSet.size()]);
    }
}