package androidx.compose.ui.graphics;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ULong;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Color.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\u001a;\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a;\u0010\n\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\n\u0010\t\u001a\u0019\u0010\r\u001a\u00020\u00072\b\b\u0001\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a7\u0010\u0012\u001a\u00020\u00072\b\b\u0001\u0010\u0001\u001a\u00020\u000b2\b\b\u0001\u0010\u0002\u001a\u00020\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u000b2\b\b\u0003\u0010\u0004\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a)\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\b\b\u0001\u0010\u0016\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001b\u0010\u001a\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a8\u0010 \u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\u0082\b¢\u0006\u0004\b \u0010!\u001a\u0013\u0010#\u001a\u00020\"*\u00020\u0007H\u0003¢\u0006\u0004\b#\u0010$\u001a\u0013\u0010%\u001a\u00020\u0000*\u00020\u0007H\u0007¢\u0006\u0004\b%\u0010&\u001a\u0013\u0010'\u001a\u00020\u000b*\u00020\u0007H\u0007¢\u0006\u0004\b'\u0010(\u001a\"\u0010+\u001a\u00020\u0007*\u00020\u00072\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00070)H\u0086\b¢\u0006\u0004\b+\u0010,\"\u001a\u00101\u001a\u00020-8\u0000X\u0081T¢\u0006\f\n\u0004\b\b\u0010.\u0012\u0004\b/\u00100\"\u001f\u00107\u001a\u000202*\u00020\u00078Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b5\u00106\u001a\u0004\b3\u00104\"\u001f\u0010:\u001a\u000202*\u00020\u00078Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b9\u00106\u001a\u0004\b8\u00104¨\u0006;"}, d2 = {"", "red", "green", "blue", "alpha", "Landroidx/compose/ui/graphics/colorspace/c;", "colorSpace", "Landroidx/compose/ui/graphics/h2;", "a", "(FFFFLandroidx/compose/ui/graphics/colorspace/c;)J", "g", "", "color", "b", "(I)J", "", "d", "(J)J", "c", "(IIII)J", "start", "stop", "fraction", "q", "(JJF)J", "background", "j", "(JJ)J", "fgC", "bgC", "fgA", "bgA", "i", "(FFFFF)F", "", "k", "(J)[F", "r", "(J)F", "t", "(J)I", "Lkotlin/Function0;", "block", "s", "(JLkotlin/jvm/functions/Function0;)J", "Lkotlin/ULong;", "J", "l", "()V", "UnspecifiedColor", "", "m", "(J)Z", "n", "(J)V", "isSpecified", "o", "p", "isUnspecified", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nColor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/graphics/InlineClassHelperKt\n+ 4 Float16.kt\nandroidx/compose/ui/graphics/Float16Kt\n*L\n1#1,659:1\n583#1:986\n583#1:987\n583#1:988\n635#1:1003\n65#2,10:660\n65#2,10:670\n65#2,10:680\n65#2,10:690\n65#2,10:708\n65#2,10:756\n65#2,10:804\n65#2,10:852\n65#2,10:976\n65#2,10:993\n34#3,4:700\n34#3,4:704\n34#3,4:989\n535#4,38:718\n535#4,38:766\n535#4,38:814\n535#4,38:862\n535#4,38:900\n535#4,38:938\n*S KotlinDebug\n*F\n+ 1 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n568#1:986\n569#1:987\n570#1:988\n646#1:1003\n387#1:660,10\n388#1:670,10\n389#1:680,10\n390#1:690,10\n403#1:708,10\n404#1:756,10\n405#1:804,10\n406#1:852,10\n537#1:976,10\n617#1:993,10\n394#1:700,4\n399#1:704,4\n607#1:989,4\n403#1:718,38\n404#1:766,38\n405#1:814,38\n441#1:862,38\n442#1:900,38\n443#1:938,38\n*E\n"})
public final class j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f32548a = 16;

    /* JADX WARN: Removed duplicated region for block: B:106:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x011b  */
    @a9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long a(float f10, float f11, float f12, float f13, @qd.l androidx.compose.ui.graphics.colorspace.c cVar) {
        int i10;
        int i11;
        int i12;
        float f14;
        float fE;
        int i13;
        int i14;
        int i15;
        int i16;
        float f15;
        float fE2;
        int i17;
        int i18;
        int i19;
        float f16;
        if (cVar.i()) {
            float f17 = f13 < 0.0f ? 0.0f : f13;
            if (f17 > 1.0f) {
                f17 = 1.0f;
            }
            int i20 = ((int) ((f17 * 255.0f) + 0.5f)) << 24;
            float f18 = f10 < 0.0f ? 0.0f : f10;
            if (f18 > 1.0f) {
                f18 = 1.0f;
            }
            int i21 = i20 | (((int) ((f18 * 255.0f) + 0.5f)) << 16);
            float f19 = f11 < 0.0f ? 0.0f : f11;
            if (f19 > 1.0f) {
                f19 = 1.0f;
            }
            int i22 = i21 | (((int) ((f19 * 255.0f) + 0.5f)) << 8);
            f16 = f12 >= 0.0f ? f12 : 0.0f;
            long j10 = i22 | ((int) (((f16 <= 1.0f ? f16 : 1.0f) * 255.0f) + 0.5f));
            ULong.h(j10);
            long j11 = j10 << 32;
            h2.t(j11);
            return j11;
        }
        if (cVar.c() != 3) {
            o3.b("Color only works with ColorSpaces with 3 components");
        }
        int iD = cVar.d();
        if (iD == -1) {
            o3.b("Unknown color space, please use a color space in ColorSpaces");
        }
        float f20 = cVar.f(0);
        float fE3 = cVar.e(0);
        if (f10 >= f20) {
            f20 = f10;
        }
        if (f20 <= fE3) {
            fE3 = f20;
        }
        int iFloatToRawIntBits = Float.floatToRawIntBits(fE3);
        int i23 = iFloatToRawIntBits >>> 31;
        int i24 = (iFloatToRawIntBits >>> 23) & 255;
        int i25 = iFloatToRawIntBits & androidx.compose.runtime.composer.linkbuffer.g.f30058e;
        if (i24 == 255) {
            i11 = i25 != 0 ? 512 : 0;
            i10 = 31;
        } else {
            i10 = i24 - 112;
            if (i10 >= 31) {
                i11 = 0;
                i10 = 49;
            } else if (i10 > 0) {
                int i26 = i25 >> 13;
                if ((iFloatToRawIntBits & 4096) != 0) {
                    i12 = (((i10 << 10) | i26) + 1) | (i23 << 15);
                    short s10 = (short) i12;
                    f14 = cVar.f(1);
                    fE = cVar.e(1);
                    if (f11 >= f14) {
                        f14 = f11;
                    }
                    if (f14 <= fE) {
                        fE = f14;
                    }
                    int iFloatToRawIntBits2 = Float.floatToRawIntBits(fE);
                    int i27 = iFloatToRawIntBits2 >>> 31;
                    i13 = (iFloatToRawIntBits2 >>> 23) & 255;
                    int i28 = iFloatToRawIntBits2 & androidx.compose.runtime.composer.linkbuffer.g.f30058e;
                    if (i13 != 255) {
                        i15 = i28 != 0 ? 512 : 0;
                        i14 = 31;
                    } else {
                        i14 = i13 - 112;
                        if (i14 >= 31) {
                            i15 = 0;
                            i14 = 49;
                        } else if (i14 > 0) {
                            int i29 = i28 >> 13;
                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                i16 = (((i14 << 10) | i29) + 1) | (i27 << 15);
                                short s11 = (short) i16;
                                f15 = cVar.f(2);
                                fE2 = cVar.e(2);
                                if (f12 >= f15) {
                                    f15 = f12;
                                }
                                if (f15 <= fE2) {
                                    fE2 = f15;
                                }
                                int iFloatToRawIntBits3 = Float.floatToRawIntBits(fE2);
                                int i30 = iFloatToRawIntBits3 >>> 31;
                                i17 = (iFloatToRawIntBits3 >>> 23) & 255;
                                int i31 = 8388607 & iFloatToRawIntBits3;
                                if (i17 == 255) {
                                    i18 = i31 != 0 ? 512 : 0;
                                    i = 31;
                                } else {
                                    int i32 = i17 - 112;
                                    if (i32 >= 31) {
                                        i18 = 0;
                                        i = 49;
                                    } else if (i32 > 0) {
                                        int i33 = i31 >> 13;
                                        if ((iFloatToRawIntBits3 & 4096) != 0) {
                                            i19 = (((i32 << 10) | i33) + 1) | (i30 << 15);
                                            short s12 = (short) i19;
                                            f16 = f13 >= 0.0f ? f13 : 0.0f;
                                            long j12 = (((long) iD) & 63) | ((((long) s10) & okhttp3.internal.ws.g.f115525t) << 48) | ((((long) s11) & okhttp3.internal.ws.g.f115525t) << 32) | ((okhttp3.internal.ws.g.f115525t & ((long) s12)) << 16) | ((((long) ((int) (((f16 <= 1.0f ? f16 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                                            ULong.h(j12);
                                            h2.t(j12);
                                            return j12;
                                        }
                                        i18 = i33;
                                        i = i32;
                                    } else if (i32 >= -10) {
                                        int i34 = (i31 | 8388608) >> (1 - i32);
                                        if ((i34 & 4096) != 0) {
                                            i34 += 8192;
                                        }
                                        i18 = i34 >> 13;
                                    } else {
                                        i18 = 0;
                                    }
                                }
                                i19 = i18 | (i30 << 15) | (i << 10);
                                short s122 = (short) i19;
                                if (f13 >= 0.0f) {
                                }
                                long j122 = (((long) iD) & 63) | ((((long) s10) & okhttp3.internal.ws.g.f115525t) << 48) | ((((long) s11) & okhttp3.internal.ws.g.f115525t) << 32) | ((okhttp3.internal.ws.g.f115525t & ((long) s122)) << 16) | ((((long) ((int) (((f16 <= 1.0f ? f16 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                                ULong.h(j122);
                                h2.t(j122);
                                return j122;
                            }
                            i15 = i29;
                        } else if (i14 >= -10) {
                            int i35 = (i28 | 8388608) >> (1 - i14);
                            if ((i35 & 4096) != 0) {
                                i35 += 8192;
                            }
                            i15 = i35 >> 13;
                            i14 = 0;
                        } else {
                            i15 = 0;
                            i14 = 0;
                        }
                    }
                    i16 = i15 | (i27 << 15) | (i14 << 10);
                    short s112 = (short) i16;
                    f15 = cVar.f(2);
                    fE2 = cVar.e(2);
                    if (f12 >= f15) {
                    }
                    if (f15 <= fE2) {
                    }
                    int iFloatToRawIntBits32 = Float.floatToRawIntBits(fE2);
                    int i302 = iFloatToRawIntBits32 >>> 31;
                    i17 = (iFloatToRawIntBits32 >>> 23) & 255;
                    int i312 = 8388607 & iFloatToRawIntBits32;
                    if (i17 == 255) {
                    }
                    i19 = i18 | (i302 << 15) | (i << 10);
                    short s1222 = (short) i19;
                    if (f13 >= 0.0f) {
                    }
                    long j1222 = (((long) iD) & 63) | ((((long) s10) & okhttp3.internal.ws.g.f115525t) << 48) | ((((long) s112) & okhttp3.internal.ws.g.f115525t) << 32) | ((okhttp3.internal.ws.g.f115525t & ((long) s1222)) << 16) | ((((long) ((int) (((f16 <= 1.0f ? f16 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                    ULong.h(j1222);
                    h2.t(j1222);
                    return j1222;
                }
                i11 = i26;
            } else if (i10 >= -10) {
                int i36 = (i25 | 8388608) >> (1 - i10);
                if ((i36 & 4096) != 0) {
                    i36 += 8192;
                }
                i11 = i36 >> 13;
                i10 = 0;
            } else {
                i11 = 0;
                i10 = 0;
            }
        }
        i12 = i11 | (i23 << 15) | (i10 << 10);
        short s102 = (short) i12;
        f14 = cVar.f(1);
        fE = cVar.e(1);
        if (f11 >= f14) {
        }
        if (f14 <= fE) {
        }
        int iFloatToRawIntBits22 = Float.floatToRawIntBits(fE);
        int i272 = iFloatToRawIntBits22 >>> 31;
        i13 = (iFloatToRawIntBits22 >>> 23) & 255;
        int i282 = iFloatToRawIntBits22 & androidx.compose.runtime.composer.linkbuffer.g.f30058e;
        if (i13 != 255) {
        }
        i16 = i15 | (i272 << 15) | (i14 << 10);
        short s1122 = (short) i16;
        f15 = cVar.f(2);
        fE2 = cVar.e(2);
        if (f12 >= f15) {
        }
        if (f15 <= fE2) {
        }
        int iFloatToRawIntBits322 = Float.floatToRawIntBits(fE2);
        int i3022 = iFloatToRawIntBits322 >>> 31;
        i17 = (iFloatToRawIntBits322 >>> 23) & 255;
        int i3122 = 8388607 & iFloatToRawIntBits322;
        if (i17 == 255) {
        }
        i19 = i18 | (i3022 << 15) | (i << 10);
        short s12222 = (short) i19;
        if (f13 >= 0.0f) {
        }
        long j12222 = (((long) iD) & 63) | ((((long) s102) & okhttp3.internal.ws.g.f115525t) << 48) | ((((long) s1122) & okhttp3.internal.ws.g.f115525t) << 32) | ((okhttp3.internal.ws.g.f115525t & ((long) s12222)) << 16) | ((((long) ((int) (((f16 <= 1.0f ? f16 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
        ULong.h(j12222);
        h2.t(j12222);
        return j12222;
    }

    @a9
    public static final long b(@androidx.annotation.l int i10) {
        long j10 = i10;
        ULong.h(j10);
        long j11 = j10 << 32;
        h2.t(j11);
        return j11;
    }

    @a9
    public static final long c(@androidx.annotation.g0(from = 0, to = 255) int i10, @androidx.annotation.g0(from = 0, to = 255) int i11, @androidx.annotation.g0(from = 0, to = 255) int i12, @androidx.annotation.g0(from = 0, to = 255) int i13) {
        return b(((i10 & 255) << 16) | ((i13 & 255) << 24) | ((i11 & 255) << 8) | (i12 & 255));
    }

    @a9
    public static final long d(long j10) {
        long j11 = j10 << 32;
        ULong.h(j11);
        h2.t(j11);
        return j11;
    }

    public static /* synthetic */ long e(float f10, float f11, float f12, float f13, androidx.compose.ui.graphics.colorspace.c cVar, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            f13 = 1.0f;
        }
        if ((i10 & 16) != 0) {
            cVar = androidx.compose.ui.graphics.colorspace.k.f32281a.K();
        }
        return a(f10, f11, f12, f13, cVar);
    }

    public static /* synthetic */ long f(int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            i13 = 255;
        }
        return c(i10, i11, i12, i13);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e9  */
    @a9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long g(float f10, float f11, float f12, float f13, @qd.l androidx.compose.ui.graphics.colorspace.c cVar) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        if (cVar.i()) {
            long j10 = (((int) ((f13 * 255.0f) + 0.5f)) << 24) | (((int) ((f10 * 255.0f) + 0.5f)) << 16) | (((int) ((f11 * 255.0f) + 0.5f)) << 8) | ((int) ((255.0f * f12) + 0.5f));
            ULong.h(j10);
            long j11 = j10 << 32;
            h2.t(j11);
            return j11;
        }
        int iFloatToRawIntBits = Float.floatToRawIntBits(f10);
        int i19 = iFloatToRawIntBits >>> 31;
        int i20 = (iFloatToRawIntBits >>> 23) & 255;
        int i21 = iFloatToRawIntBits & androidx.compose.runtime.composer.linkbuffer.g.f30058e;
        int i22 = 31;
        int i23 = 0;
        if (i20 == 255) {
            i11 = i21 != 0 ? 512 : 0;
            i10 = 31;
        } else {
            i10 = i20 - 112;
            if (i10 >= 31) {
                i10 = 49;
                i11 = 0;
            } else if (i10 > 0) {
                int i24 = i21 >> 13;
                if ((iFloatToRawIntBits & 4096) != 0) {
                    i12 = (((i10 << 10) | i24) + 1) | (i19 << 15);
                    short s10 = (short) i12;
                    int iFloatToRawIntBits2 = Float.floatToRawIntBits(f11);
                    int i25 = iFloatToRawIntBits2 >>> 31;
                    i13 = (iFloatToRawIntBits2 >>> 23) & 255;
                    int i26 = iFloatToRawIntBits2 & androidx.compose.runtime.composer.linkbuffer.g.f30058e;
                    if (i13 != 255) {
                        i15 = i26 != 0 ? 512 : 0;
                        i14 = 31;
                    } else {
                        i14 = i13 - 112;
                        if (i14 >= 31) {
                            i14 = 49;
                            i15 = 0;
                        } else if (i14 > 0) {
                            int i27 = i26 >> 13;
                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                i16 = (((i14 << 10) | i27) + 1) | (i25 << 15);
                                short s11 = (short) i16;
                                int iFloatToRawIntBits3 = Float.floatToRawIntBits(f12);
                                int i28 = iFloatToRawIntBits3 >>> 31;
                                i17 = (iFloatToRawIntBits3 >>> 23) & 255;
                                int i29 = 8388607 & iFloatToRawIntBits3;
                                if (i17 == 255) {
                                    i23 = i29 == 0 ? 0 : 512;
                                } else {
                                    int i30 = i17 - 112;
                                    if (i30 >= 31) {
                                        i22 = 49;
                                    } else if (i30 > 0) {
                                        i23 = i29 >> 13;
                                        if ((iFloatToRawIntBits3 & 4096) != 0) {
                                            i18 = (((i30 << 10) | i23) + 1) | (i28 << 15);
                                            long jMax = ((((long) ((short) i18)) & okhttp3.internal.ws.g.f115525t) << 16) | ((((long) s10) & okhttp3.internal.ws.g.f115525t) << 48) | ((((long) s11) & okhttp3.internal.ws.g.f115525t) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f13, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.d()) & 63);
                                            ULong.h(jMax);
                                            h2.t(jMax);
                                            return jMax;
                                        }
                                        i22 = i30;
                                    } else if (i30 >= -10) {
                                        int i31 = (i29 | 8388608) >> (1 - i30);
                                        if ((i31 & 4096) != 0) {
                                            i31 += 8192;
                                        }
                                        i22 = 0;
                                        i23 = i31 >> 13;
                                    } else {
                                        i22 = 0;
                                    }
                                }
                                i18 = (i28 << 15) | (i22 << 10) | i23;
                                long jMax2 = ((((long) ((short) i18)) & okhttp3.internal.ws.g.f115525t) << 16) | ((((long) s10) & okhttp3.internal.ws.g.f115525t) << 48) | ((((long) s11) & okhttp3.internal.ws.g.f115525t) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f13, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.d()) & 63);
                                ULong.h(jMax2);
                                h2.t(jMax2);
                                return jMax2;
                            }
                            i15 = i27;
                        } else if (i14 >= -10) {
                            int i32 = (i26 | 8388608) >> (1 - i14);
                            if ((i32 & 4096) != 0) {
                                i32 += 8192;
                            }
                            i15 = i32 >> 13;
                            i14 = 0;
                        } else {
                            i15 = 0;
                            i14 = 0;
                        }
                    }
                    i16 = i15 | (i25 << 15) | (i14 << 10);
                    short s112 = (short) i16;
                    int iFloatToRawIntBits32 = Float.floatToRawIntBits(f12);
                    int i282 = iFloatToRawIntBits32 >>> 31;
                    i17 = (iFloatToRawIntBits32 >>> 23) & 255;
                    int i292 = 8388607 & iFloatToRawIntBits32;
                    if (i17 == 255) {
                    }
                    i18 = (i282 << 15) | (i22 << 10) | i23;
                    long jMax22 = ((((long) ((short) i18)) & okhttp3.internal.ws.g.f115525t) << 16) | ((((long) s10) & okhttp3.internal.ws.g.f115525t) << 48) | ((((long) s112) & okhttp3.internal.ws.g.f115525t) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f13, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.d()) & 63);
                    ULong.h(jMax22);
                    h2.t(jMax22);
                    return jMax22;
                }
                i11 = i24;
            } else if (i10 >= -10) {
                int i33 = (i21 | 8388608) >> (1 - i10);
                if ((i33 & 4096) != 0) {
                    i33 += 8192;
                }
                i11 = i33 >> 13;
                i10 = 0;
            } else {
                i11 = 0;
                i10 = 0;
            }
        }
        i12 = i11 | (i19 << 15) | (i10 << 10);
        short s102 = (short) i12;
        int iFloatToRawIntBits22 = Float.floatToRawIntBits(f11);
        int i252 = iFloatToRawIntBits22 >>> 31;
        i13 = (iFloatToRawIntBits22 >>> 23) & 255;
        int i262 = iFloatToRawIntBits22 & androidx.compose.runtime.composer.linkbuffer.g.f30058e;
        if (i13 != 255) {
        }
        i16 = i15 | (i252 << 15) | (i14 << 10);
        short s1122 = (short) i16;
        int iFloatToRawIntBits322 = Float.floatToRawIntBits(f12);
        int i2822 = iFloatToRawIntBits322 >>> 31;
        i17 = (iFloatToRawIntBits322 >>> 23) & 255;
        int i2922 = 8388607 & iFloatToRawIntBits322;
        if (i17 == 255) {
        }
        i18 = (i2822 << 15) | (i22 << 10) | i23;
        long jMax222 = ((((long) ((short) i18)) & okhttp3.internal.ws.g.f115525t) << 16) | ((((long) s102) & okhttp3.internal.ws.g.f115525t) << 48) | ((((long) s1122) & okhttp3.internal.ws.g.f115525t) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f13, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.d()) & 63);
        ULong.h(jMax222);
        h2.t(jMax222);
        return jMax222;
    }

    public static /* synthetic */ long h(float f10, float f11, float f12, float f13, androidx.compose.ui.graphics.colorspace.c cVar, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            f13 = 1.0f;
        }
        if ((i10 & 16) != 0) {
            cVar = androidx.compose.ui.graphics.colorspace.k.f32281a.K();
        }
        return g(f10, f11, f12, f13, cVar);
    }

    private static final float i(float f10, float f11, float f12, float f13, float f14) {
        if (f14 == 0.0f) {
            return 0.0f;
        }
        return (((1.0f - f12) * (f11 * f13)) + (f10 * f12)) / f14;
    }

    @a9
    public static final long j(long j10, long j11) {
        float f10;
        float f11;
        long jU = h2.u(j10, h2.E(j11));
        float fA = h2.A(j11);
        float fA2 = h2.A(jU);
        float f12 = 1.0f - fA2;
        float f13 = (fA * f12) + fA2;
        float fI = h2.I(jU);
        float fI2 = h2.I(j11);
        float f14 = 0.0f;
        if (f13 == 0.0f) {
            f10 = 0.0f;
        } else {
            f10 = (((fI2 * fA) * f12) + (fI * fA2)) / f13;
        }
        float fG = h2.G(jU);
        float fG2 = h2.G(j11);
        if (f13 == 0.0f) {
            f11 = 0.0f;
        } else {
            f11 = (((fG2 * fA) * f12) + (fG * fA2)) / f13;
        }
        float fC = h2.C(jU);
        float fC2 = h2.C(j11);
        if (f13 != 0.0f) {
            f14 = (((fC2 * fA) * f12) + (fC * fA2)) / f13;
        }
        return g(f10, f11, f14, f13, h2.E(j11));
    }

    @androidx.annotation.e1(4)
    private static final float[] k(long j10) {
        return new float[]{h2.I(j10), h2.G(j10), h2.C(j10), h2.A(j10)};
    }

    @PublishedApi
    public static /* synthetic */ void l() {
    }

    public static final boolean m(long j10) {
        return j10 != 16;
    }

    @a9
    public static /* synthetic */ void n(long j10) {
    }

    public static final boolean o(long j10) {
        return j10 == 16;
    }

    @a9
    public static /* synthetic */ void p(long j10) {
    }

    @a9
    public static final long q(long j10, long j11, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10) {
        androidx.compose.ui.graphics.colorspace.c cVarH = androidx.compose.ui.graphics.colorspace.k.f32281a.H();
        long jU = h2.u(j10, cVarH);
        long jU2 = h2.u(j11, cVarH);
        float fA = h2.A(jU);
        float fI = h2.I(jU);
        float fG = h2.G(jU);
        float fC = h2.C(jU);
        float fA2 = h2.A(jU2);
        float fI2 = h2.I(jU2);
        float fG2 = h2.G(jU2);
        float fC2 = h2.C(jU2);
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        if (f10 > 1.0f) {
            f10 = 1.0f;
        }
        return h2.u(g(androidx.compose.ui.util.f.r(fI, fI2, f10), androidx.compose.ui.util.f.r(fG, fG2, f10), androidx.compose.ui.util.f.r(fC, fC2, f10), androidx.compose.ui.util.f.r(fA, fA2, f10), cVarH), h2.E(j11));
    }

    @a9
    public static final float r(long j10) {
        androidx.compose.ui.graphics.colorspace.c cVarE = h2.E(j10);
        long jG = cVarE.g();
        androidx.compose.ui.graphics.colorspace.b.f32240b.getClass();
        if (!androidx.compose.ui.graphics.colorspace.b.h(jG, androidx.compose.ui.graphics.colorspace.b.f32241c)) {
            o3.b("The specified color must be encoded in an RGB color space. The supplied color space is " + ((Object) androidx.compose.ui.graphics.colorspace.b.l(cVarE.g())));
        }
        androidx.compose.ui.graphics.colorspace.n nVarL = ((androidx.compose.ui.graphics.colorspace.j0) cVarE).L();
        double dA = nVarL.a(h2.I(j10));
        float fA = (float) ((nVarL.a(h2.C(j10)) * 0.0722d) + (nVarL.a(h2.G(j10)) * 0.7152d) + (dA * 0.2126d));
        if (fA < 0.0f) {
            fA = 0.0f;
        }
        if (fA > 1.0f) {
            return 1.0f;
        }
        return fA;
    }

    public static final long s(long j10, @qd.l Function0<h2> function0) {
        return j10 != 16 ? j10 : function0.invoke().M();
    }

    @androidx.annotation.l
    @a9
    public static final int t(long j10) {
        return (int) (h2.u(j10, androidx.compose.ui.graphics.colorspace.k.f32281a.K()) >>> 32);
    }
}