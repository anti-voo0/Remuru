package androidx.media3.exoplayer.audio;

import android.media.AudioDescriptor;
import android.os.Build;
import com.google.common.collect.k6;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: compiled from: AudioDescriptorUtil.java */
/* JADX INFO: loaded from: classes3.dex */
final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f51101a = "AudioDescriptorUtil";

    private p() {
    }

    public static /* synthetic */ int a(Integer num, Integer num2) {
        return Integer.bitCount(num2.intValue()) - Integer.bitCount(num.intValue());
    }

    public static k6<Integer> b(List<AudioDescriptor> list) {
        if (Build.VERSION.SDK_INT < 34 || list == null) {
            return k6.I();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<AudioDescriptor> it = list.iterator();
        while (it.hasNext()) {
            AudioDescriptor audioDescriptorA = k.a(it.next());
            if (audioDescriptorA.getStandard() == 2) {
                byte[] descriptor = audioDescriptorA.getDescriptor();
                if (descriptor.length != 3) {
                    androidx.media3.common.util.c0.n("AudioDescriptorUtil", "Invalid SADB length: " + descriptor.length);
                } else {
                    arrayList.add(Integer.valueOf(d(descriptor)));
                }
            }
        }
        arrayList.sort(new n());
        return k6.z(arrayList);
    }

    public static k6<Integer> c(List<AudioDescriptor> list) {
        if (Build.VERSION.SDK_INT < 31 || list == null) {
            return k6.I();
        }
        TreeSet treeSet = new TreeSet(Comparator.comparing(new o()).reversed());
        Iterator<AudioDescriptor> it = list.iterator();
        while (it.hasNext()) {
            AudioDescriptor audioDescriptorA = k.a(it.next());
            if (audioDescriptorA.getStandard() == 1) {
                byte[] descriptor = audioDescriptorA.getDescriptor();
                if (descriptor.length != 3) {
                    androidx.media3.common.util.c0.n("AudioDescriptorUtil", "Invalid SAD length: " + descriptor.length);
                } else {
                    byte b10 = descriptor[0];
                    int i10 = (b10 & 7) + 1;
                    if (((b10 >> 3) & 15) == 1) {
                        treeSet.add(Integer.valueOf(androidx.media3.common.util.r1.d0(i10)));
                    }
                }
            }
        }
        return k6.z(treeSet);
    }

    @androidx.annotation.m1(otherwise = 2)
    static int d(byte[] bArr) {
        if (Build.VERSION.SDK_INT >= 34 && bArr.length == 3) {
            byte b10 = bArr[0];
            i = (b10 & 1) != 0 ? 12 : 0;
            if ((b10 & 2) != 0) {
                i |= 32;
            }
            if ((b10 & 4) != 0) {
                i |= 16;
            }
            if ((b10 & 8) != 0) {
                i |= 192;
            }
            if ((b10 & com.google.common.base.c.f81827r) != 0) {
                i |= 1024;
            }
            if ((b10 & 32) != 0) {
                i |= com.google.android.material.internal.g0.f79620a;
            }
            if ((b10 & 128) != 0) {
                i |= 201326592;
            }
            byte b11 = bArr[1];
            if ((b11 & 1) != 0) {
                i |= 81920;
            }
            if ((b11 & 2) != 0) {
                i |= 8192;
            }
            if ((b11 & 4) != 0) {
                i |= 32768;
            }
            if ((b11 & 8) != 0) {
                i |= 6144;
            }
            if ((b11 & com.google.common.base.c.f81827r) != 0) {
                i |= 33554432;
            }
            if ((b11 & 32) != 0) {
                i |= 262144;
            }
            if ((b11 & com.google.common.primitives.t.f84657a) != 0) {
                i |= 6144;
            }
            if ((b11 & 128) != 0) {
                i |= 3145728;
            }
            byte b12 = bArr[2];
            if ((b12 & 1) != 0) {
                i |= 655360;
            }
            if ((b12 & 2) != 0) {
                i |= 8388608;
            }
            if ((b12 & 4) != 0) {
                return 20971520 | i;
            }
        }
        return i;
    }
}