package org.webrtc;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import com.sand.airdroid.h2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.log4j.Logger;

/* JADX INFO: compiled from: CodecUtils.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lorg/webrtc/CodecUtils;", "", "<init>", "()V", "Companion", "libjingle_peerconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCodecUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CodecUtils.kt\norg/webrtc/CodecUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,98:1\n1#2:99\n*E\n"})
public final class CodecUtils {

    @qd.l
    private static final Set<String> LEGACY_BLOCK_SET;

    @qd.l
    private static Set<String> blockDecoderSet;

    @qd.l
    public static final Companion Companion = new Companion(null);
    private static final Logger logger = Logger.getLogger("CodecUtils");

    /* JADX INFO: compiled from: CodecUtils.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\f\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0007J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\tH\u0007J\u0018\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\tH\u0007J\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u000f2\u0006\u0010\u0015\u001a\u00020\u0011J\u0012\u0010\u0018\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lorg/webrtc/CodecUtils$Companion;", "", "<init>", "()V", "logger", "Lorg/apache/log4j/Logger;", "kotlin.jvm.PlatformType", "LEGACY_BLOCK_SET", "", "", "blockDecoderSet", "", "addBlockList", "", "list", "", "clearLegacyList", "", "isBlockedDecoder", "codec", "isSupportHwCodec", "isEncoder", "codecName", "getHwCodecList", "isHardwareAccelerated", "codecInfo", "Landroid/media/MediaCodecInfo;", "libjingle_peerconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCodecUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CodecUtils.kt\norg/webrtc/CodecUtils$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,98:1\n1869#2,2:99\n1761#2,3:104\n1563#2:109\n1634#2,3:110\n3919#3:101\n4434#3:102\n12970#3:103\n12971#3:107\n4435#3:108\n*S KotlinDebug\n*F\n+ 1 CodecUtils.kt\norg/webrtc/CodecUtils$Companion\n*L\n34#1:99,2\n75#1:104,3\n80#1:109\n80#1:110,3\n70#1:101\n70#1:102\n73#1:103\n73#1:107\n70#1:108\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void addBlockList$default(Companion companion, List list, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            companion.addBlockList(list, z10);
        }

        private final boolean isHardwareAccelerated(MediaCodecInfo mediaCodecInfo) {
            if (mediaCodecInfo == null) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 29) {
                boolean zIsHardwareAccelerated = mediaCodecInfo.isHardwareAccelerated();
                h2.a("isHardwareAccelerated: sdk Q and above, isHardwareAccelerated: ", zIsHardwareAccelerated, CodecUtils.logger);
                return zIsHardwareAccelerated;
            }
            String name = mediaCodecInfo.getName();
            Intrinsics.o(name, "getName(...)");
            boolean zC = new Regex("google|android").c(name);
            CodecUtils.logger.debug("isHardwareAccelerated: under sdk Q, codecInfo.name: " + mediaCodecInfo.getName() + ", result: " + zC);
            return !zC;
        }

        @JvmStatic
        public final void addBlockList(@qd.m List<String> list, boolean z10) {
            if (z10) {
                CodecUtils.blockDecoderSet.clear();
            }
            if (list != null) {
                CodecUtils.blockDecoderSet.addAll(list);
            }
            CodecUtils.logger.info("addBlockSet: " + CodecUtils.blockDecoderSet);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v21 */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v4, types: [int] */
        /* JADX WARN: Type inference failed for: r13v0 */
        /* JADX WARN: Type inference failed for: r13v1, types: [int] */
        /* JADX WARN: Type inference failed for: r13v3 */
        /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Iterable, java.util.ArrayList, java.util.Collection] */
        @qd.l
        public final List<String> getHwCodecList(boolean z10) {
            MediaCodecInfo[] mediaCodecInfoArr;
            boolean z11;
            List list;
            boolean z12;
            boolean z13;
            boolean z14 = false;
            MediaCodecList mediaCodecList = new MediaCodecList(0);
            List listQ = CollectionsKt.Q("avc", "vp8", "vp9", "av01");
            MediaCodecInfo[] codecInfos = mediaCodecList.getCodecInfos();
            Intrinsics.o(codecInfos, "getCodecInfos(...)");
            ?? arrayList = new ArrayList();
            int length = codecInfos.length;
            int i10 = 0;
            while (i10 < length) {
                MediaCodecInfo mediaCodecInfo = codecInfos[i10];
                boolean zIsHardwareAccelerated = CodecUtils.Companion.isHardwareAccelerated(mediaCodecInfo);
                boolean z15 = mediaCodecInfo.isEncoder() == z10 ? true : z14;
                String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                Intrinsics.o(supportedTypes, "getSupportedTypes(...)");
                int length2 = supportedTypes.length;
                ?? r13 = z14;
                while (true) {
                    if (r13 >= length2) {
                        mediaCodecInfoArr = codecInfos;
                        z11 = z14;
                        list = listQ;
                        z12 = z11;
                        break;
                    }
                    String str = supportedTypes[r13];
                    Intrinsics.m(str);
                    mediaCodecInfoArr = codecInfos;
                    boolean zJ2 = StringsKt.J2(str, "video", z14, 2, null);
                    List list2 = listQ;
                    if ((list2 instanceof Collection) && list2.isEmpty()) {
                        list = listQ;
                        z11 = false;
                        z13 = false;
                    } else {
                        Iterator it = list2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                list = listQ;
                                z11 = false;
                                z13 = false;
                                break;
                            }
                            String str2 = (String) it.next();
                            Iterator it2 = it;
                            list = listQ;
                            z11 = false;
                            if (StringsKt.n3(str, str2, false, 2, null)) {
                                z13 = true;
                                break;
                            }
                            listQ = list;
                            it = it2;
                        }
                    }
                    if (zJ2 && z13) {
                        z12 = true;
                        break;
                    }
                    z14 = z11;
                    codecInfos = mediaCodecInfoArr;
                    listQ = list;
                    r13++;
                }
                if (zIsHardwareAccelerated && z15 && z12) {
                    arrayList.add(mediaCodecInfo);
                }
                i10++;
                z14 = z11;
                codecInfos = mediaCodecInfoArr;
                listQ = list;
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.d0(arrayList, 10));
            int size = arrayList.size();
            for (?? r02 = z14; r02 < size; r02++) {
                arrayList2.add(((MediaCodecInfo) arrayList.get(r02)).getName());
            }
            return arrayList2;
        }

        @JvmStatic
        public final boolean isBlockedDecoder(@qd.l String codec) {
            Intrinsics.p(codec, "codec");
            Set set = CodecUtils.blockDecoderSet;
            CodecUtils.logger.info("isBlockedDecoder: codec: " + codec + ", block list: " + set);
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (StringsKt.k3(codec, (String) it.next(), true)) {
                    return true;
                }
            }
            return false;
        }

        @JvmStatic
        public final boolean isSupportHwCodec(boolean z10, @qd.l String codecName) {
            Intrinsics.p(codecName, "codecName");
            String str = codecName.equals(n8.a.VIDEO_CODEC_H264.b()) ? "avc" : codecName.equals(n8.a.VIDEO_CODEC_VP8.b()) ? "vp8" : codecName.equals(n8.a.VIDEO_CODEC_VP9.b()) ? "vp9" : codecName.equals(n8.a.VIDEO_CODEC_AV1.b()) ? "av01" : codecName;
            CodecUtils.logger.debug("isSupportHwCodec: isEncoder: " + z10 + ", codecName: " + codecName + ", mimeType: " + str);
            MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
            Intrinsics.o(codecInfos, "getCodecInfos(...)");
            int length = codecInfos.length;
            for (int i10 = 0; i10 < length; i10++) {
                MediaCodecInfo mediaCodecInfo = codecInfos[i10];
                Logger logger = CodecUtils.logger;
                String name = mediaCodecInfo.getName();
                String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                Intrinsics.o(supportedTypes, "getSupportedTypes(...)");
                List listCz = ArraysKt.cz(supportedTypes);
                boolean zIsEncoder = mediaCodecInfo.isEncoder();
                StringBuilder sb2 = new StringBuilder("isSupportHwCodec: name: ");
                sb2.append(name);
                sb2.append(", supportedTypes: ");
                sb2.append(listCz);
                sb2.append(", isEncoder: ");
                com.sand.airdroid.audio.c.a(sb2, zIsEncoder, logger);
                if (isHardwareAccelerated(mediaCodecInfo) && mediaCodecInfo.isEncoder() == z10) {
                    String name2 = mediaCodecInfo.getName();
                    Intrinsics.o(name2, "getName(...)");
                    if (StringsKt.k3(name2, str, true)) {
                        return true;
                    }
                }
            }
            return false;
        }

        private Companion() {
        }
    }

    static {
        Set<String> setU = SetsKt.u("OMX.rk", "OMX.MS.VP8", "OMX.MTK", "c2.unisoc.vp8", "OMX.amlogic.vp8.decoder.sw", "c2.mtk.vpx.decoder", "OMX.sprd.vpx.decoder", "OMX.amlogic.vp9.decoder.awesome");
        LEGACY_BLOCK_SET = setU;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(setU);
        blockDecoderSet = linkedHashSet;
    }

    @JvmStatic
    public static final void addBlockList(@qd.m List<String> list, boolean z10) {
        Companion.addBlockList(list, z10);
    }

    @JvmStatic
    public static final boolean isBlockedDecoder(@qd.l String str) {
        return Companion.isBlockedDecoder(str);
    }

    @JvmStatic
    public static final boolean isSupportHwCodec(boolean z10, @qd.l String str) {
        return Companion.isSupportHwCodec(z10, str);
    }
}