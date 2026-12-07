package org.webrtc;

import java.util.Arrays;
import java.util.LinkedHashSet;
import org.apache.log4j.Logger;
import org.webrtc.EglBase;

/* JADX INFO: loaded from: classes8.dex */
public class SandVideoEncoderFactory implements VideoEncoderFactory {
    private static final Logger logger = Logger.getLogger("SandVideoEncoderFactory");
    private final VideoEncoderFactory hardwareVideoEncoderFactory;
    private final boolean isHwAcc;
    private final VideoEncoderFactory platformSoftwareVideoEncoderFactory;
    private final VideoEncoderFactory softwareVideoEncoderFactory = new SoftwareVideoEncoderFactory();

    public SandVideoEncoderFactory(boolean z10, EglBase.Context context, boolean z11, boolean z12) {
        this.isHwAcc = z10;
        this.hardwareVideoEncoderFactory = new HardwareVideoEncoderFactory(context, z11, z12);
        this.platformSoftwareVideoEncoderFactory = new PlatformSoftwareVideoEncoderFactory(context, z11, z12);
    }

    @Override // org.webrtc.VideoEncoderFactory
    @androidx.annotation.q0
    public VideoEncoder createEncoder(VideoCodecInfo videoCodecInfo) {
        Logger logger2 = logger;
        StringBuilder sb2 = new StringBuilder("createEncoder: ");
        sb2.append(videoCodecInfo.getName());
        sb2.append(", isHwAcc: ");
        com.sand.airdroid.audio.c.a(sb2, this.isHwAcc, logger2);
        VideoEncoder videoEncoderCreateEncoder = this.softwareVideoEncoderFactory.createEncoder(videoCodecInfo);
        VideoEncoder videoEncoderCreateEncoder2 = this.platformSoftwareVideoEncoderFactory.createEncoder(videoCodecInfo);
        if (this.isHwAcc) {
            VideoEncoder videoEncoderCreateEncoder3 = this.hardwareVideoEncoderFactory.createEncoder(videoCodecInfo);
            if (videoEncoderCreateEncoder3 != null && videoEncoderCreateEncoder2 != null && videoEncoderCreateEncoder != null) {
                return new VideoEncoderFallback(new VideoEncoderFallback(videoEncoderCreateEncoder, videoEncoderCreateEncoder2), videoEncoderCreateEncoder3);
            }
            if (videoEncoderCreateEncoder3 != null) {
                return videoEncoderCreateEncoder3;
            }
        } else {
            if (videoEncoderCreateEncoder != null && videoEncoderCreateEncoder2 != null) {
                return new VideoEncoderFallback(videoEncoderCreateEncoder, videoEncoderCreateEncoder2);
            }
            if (videoEncoderCreateEncoder2 != null) {
                return videoEncoderCreateEncoder2;
            }
        }
        return videoEncoderCreateEncoder;
    }

    @Override // org.webrtc.VideoEncoderFactory
    public VideoCodecInfo[] getSupportedCodecs() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(Arrays.asList(this.softwareVideoEncoderFactory.getSupportedCodecs()));
        linkedHashSet.addAll(Arrays.asList(this.hardwareVideoEncoderFactory.getSupportedCodecs()));
        VideoEncoderFactory videoEncoderFactory = this.platformSoftwareVideoEncoderFactory;
        if (videoEncoderFactory != null) {
            linkedHashSet.addAll(Arrays.asList(videoEncoderFactory.getSupportedCodecs()));
        }
        return (VideoCodecInfo[]) linkedHashSet.toArray(new VideoCodecInfo[linkedHashSet.size()]);
    }
}