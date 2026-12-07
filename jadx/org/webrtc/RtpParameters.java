package org.webrtc;

import java.util.List;
import java.util.Map;
import org.apache.log4j.Logger;
import org.webrtc.MediaStreamTrack;

/* JADX INFO: loaded from: classes8.dex */
public class RtpParameters {
    private static final Logger logger = Logger.getLogger("RtpParameters");
    public final List<Codec> codecs;

    @androidx.annotation.q0
    public DegradationPreference degradationPreference;
    public final List<Encoding> encodings;
    private final List<HeaderExtension> headerExtensions;
    private final Rtcp rtcp;
    public final String transactionId;

    public static class Codec {
        public Integer clockRate;
        MediaStreamTrack.MediaType kind;
        public String name;
        public Integer numChannels;
        public Map<String, String> parameters;
        public int payloadType;

        @CalledByNative("Codec")
        Codec(int i10, String str, MediaStreamTrack.MediaType mediaType, Integer num, Integer num2, Map<String, String> map) {
            this.payloadType = i10;
            this.name = str;
            this.kind = mediaType;
            this.clockRate = num;
            this.numChannels = num2;
            this.parameters = map;
        }

        @CalledByNative("Codec")
        Integer getClockRate() {
            return this.clockRate;
        }

        @CalledByNative("Codec")
        MediaStreamTrack.MediaType getKind() {
            return this.kind;
        }

        @CalledByNative("Codec")
        String getName() {
            return this.name;
        }

        @CalledByNative("Codec")
        Integer getNumChannels() {
            return this.numChannels;
        }

        @CalledByNative("Codec")
        Map getParameters() {
            return this.parameters;
        }

        @CalledByNative("Codec")
        int getPayloadType() {
            return this.payloadType;
        }
    }

    public enum DegradationPreference {
        MAINTAIN_FRAMERATE_AND_RESOLUTION,
        MAINTAIN_FRAMERATE,
        MAINTAIN_RESOLUTION,
        BALANCED,
        DISABLED;

        @CalledByNative("DegradationPreference")
        static DegradationPreference fromNativeIndex(int i10) {
            return values()[i10];
        }
    }

    public static class HeaderExtension {
        private final boolean encrypted;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private final int f118022id;
        private final String uri;

        @CalledByNative("HeaderExtension")
        HeaderExtension(String str, int i10, boolean z10) {
            this.uri = str;
            this.f118022id = i10;
            this.encrypted = z10;
        }

        @CalledByNative("HeaderExtension")
        public boolean getEncrypted() {
            return this.encrypted;
        }

        @CalledByNative("HeaderExtension")
        public int getId() {
            return this.f118022id;
        }

        @CalledByNative("HeaderExtension")
        public String getUri() {
            return this.uri;
        }
    }

    public static class Rtcp {
        private final String cname;
        private final boolean reducedSize;

        @CalledByNative("Rtcp")
        Rtcp(String str, boolean z10) {
            this.cname = str;
            this.reducedSize = z10;
        }

        @CalledByNative("Rtcp")
        public String getCname() {
            return this.cname;
        }

        @CalledByNative("Rtcp")
        public boolean getReducedSize() {
            return this.reducedSize;
        }
    }

    @CalledByNative
    RtpParameters(String str, DegradationPreference degradationPreference, Rtcp rtcp, List<HeaderExtension> list, List<Encoding> list2, List<Codec> list3) {
        this.transactionId = str;
        if (degradationPreference != null) {
            this.degradationPreference = degradationPreference;
        }
        if (this.degradationPreference == null) {
            this.degradationPreference = DegradationPreference.BALANCED;
        }
        logger.info("DegradationPreference " + this.degradationPreference);
        this.rtcp = rtcp;
        this.headerExtensions = list;
        this.encodings = list2;
        this.codecs = list3;
    }

    @CalledByNative
    List<Codec> getCodecs() {
        return this.codecs;
    }

    @CalledByNative
    DegradationPreference getDegradationPreference() {
        return this.degradationPreference;
    }

    @CalledByNative
    List<Encoding> getEncodings() {
        return this.encodings;
    }

    @CalledByNative
    public List<HeaderExtension> getHeaderExtensions() {
        return this.headerExtensions;
    }

    @CalledByNative
    public Rtcp getRtcp() {
        return this.rtcp;
    }

    @CalledByNative
    String getTransactionId() {
        return this.transactionId;
    }

    public static class Encoding {
        public boolean active;
        public boolean adaptiveAudioPacketTime;
        public double bitratePriority;

        @androidx.annotation.q0
        public Integer maxBitrateBps;

        @androidx.annotation.q0
        public Integer maxFramerate;

        @androidx.annotation.q0
        public Integer minBitrateBps;
        public int networkPriority;

        @androidx.annotation.q0
        public Integer numTemporalLayers;

        @androidx.annotation.q0
        public String rid;

        @androidx.annotation.q0
        public Double scaleResolutionDownBy;
        public Long ssrc;

        public Encoding(String str, boolean z10, Double d10) {
            this.bitratePriority = 1.0d;
            this.networkPriority = 1;
            this.rid = str;
            this.active = z10;
            this.scaleResolutionDownBy = d10;
        }

        @CalledByNative("Encoding")
        boolean getActive() {
            return this.active;
        }

        @CalledByNative("Encoding")
        boolean getAdaptivePTime() {
            return this.adaptiveAudioPacketTime;
        }

        @CalledByNative("Encoding")
        double getBitratePriority() {
            return this.bitratePriority;
        }

        @androidx.annotation.q0
        @CalledByNative("Encoding")
        Integer getMaxBitrateBps() {
            return this.maxBitrateBps;
        }

        @androidx.annotation.q0
        @CalledByNative("Encoding")
        Integer getMaxFramerate() {
            return this.maxFramerate;
        }

        @androidx.annotation.q0
        @CalledByNative("Encoding")
        Integer getMinBitrateBps() {
            return this.minBitrateBps;
        }

        @CalledByNative("Encoding")
        int getNetworkPriority() {
            return this.networkPriority;
        }

        @androidx.annotation.q0
        @CalledByNative("Encoding")
        Integer getNumTemporalLayers() {
            return this.numTemporalLayers;
        }

        @androidx.annotation.q0
        @CalledByNative("Encoding")
        String getRid() {
            return this.rid;
        }

        @androidx.annotation.q0
        @CalledByNative("Encoding")
        Double getScaleResolutionDownBy() {
            return this.scaleResolutionDownBy;
        }

        @CalledByNative("Encoding")
        Long getSsrc() {
            return this.ssrc;
        }

        @CalledByNative("Encoding")
        Encoding(String str, boolean z10, double d10, int i10, Integer num, Integer num2, Integer num3, Integer num4, Double d11, Long l10, boolean z11) {
            this.rid = str;
            this.active = z10;
            this.bitratePriority = d10;
            this.networkPriority = i10;
            this.maxBitrateBps = num;
            this.minBitrateBps = num2;
            this.maxFramerate = num3;
            this.numTemporalLayers = num4;
            this.scaleResolutionDownBy = d11;
            this.ssrc = l10;
            this.adaptiveAudioPacketTime = z11;
        }
    }
}