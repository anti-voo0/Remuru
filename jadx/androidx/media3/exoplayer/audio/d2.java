package androidx.media3.exoplayer.audio;

import android.media.AudioDeviceInfo;
import android.media.AudioProfile;
import android.os.Build;
import com.google.common.collect.k6;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: compiled from: SpeakerLayoutUtil.java */
/* JADX INFO: loaded from: classes3.dex */
final class d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f50844a = "SpeakerLayoutUtil";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final k6<Integer> f50845b = k6.J(12);

    private d2() {
    }

    private static k6<Integer> a() {
        return f50845b;
    }

    private static k6<Integer> b(AudioDeviceInfo audioDeviceInfo) {
        int iA;
        if (Build.VERSION.SDK_INT >= 36 && (iA = c2.a(audioDeviceInfo)) != 0 && iA != 1) {
            return k6.J(Integer.valueOf(iA));
        }
        androidx.media3.common.util.c0.n("SpeakerLayoutUtil", "Built-in speaker's getSpeakerLayoutChannelMask not usable, defaulting to stereo.");
        return f50845b;
    }

    @androidx.annotation.x0(31)
    private static k6<Integer> c(AudioDeviceInfo audioDeviceInfo) {
        k6<Integer> k6VarF = f(audioDeviceInfo);
        if (!k6VarF.isEmpty()) {
            return k6VarF;
        }
        k6<Integer> k6VarC = p.c(b2.a(audioDeviceInfo));
        return !k6VarC.isEmpty() ? k6VarC : f50845b;
    }

    @androidx.annotation.x0(31)
    private static k6<Integer> d(AudioDeviceInfo audioDeviceInfo) {
        k6<Integer> k6VarF = f(audioDeviceInfo);
        if (!k6VarF.isEmpty()) {
            return k6VarF;
        }
        List listA = b2.a(audioDeviceInfo);
        if (Build.VERSION.SDK_INT >= 34) {
            k6<Integer> k6VarB = p.b(listA);
            if (!k6VarB.isEmpty()) {
                return k6VarB;
            }
        }
        k6<Integer> k6VarC = p.c(listA);
        return !k6VarC.isEmpty() ? k6VarC : f50845b;
    }

    @androidx.annotation.x0(31)
    private static k6<Integer> e(AudioDeviceInfo audioDeviceInfo) {
        k6<Integer> k6VarF = f(audioDeviceInfo);
        return !k6VarF.isEmpty() ? k6VarF : f50845b;
    }

    @androidx.annotation.x0(31)
    private static k6<Integer> f(AudioDeviceInfo audioDeviceInfo) {
        List listA = a2.a(audioDeviceInfo);
        TreeSet treeSet = new TreeSet(Comparator.comparing(new o()).reversed());
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            AudioProfile audioProfileA = a.a(it.next());
            if (b.a(audioProfileA) != 1 && androidx.media3.common.util.r1.p1(c.a(audioProfileA))) {
                for (int i10 : d.a(audioProfileA)) {
                    treeSet.add(Integer.valueOf(i10));
                }
            }
        }
        return k6.z(treeSet);
    }

    public static k6<Integer> g(AudioDeviceInfo audioDeviceInfo) {
        if (r1.a(audioDeviceInfo.getType())) {
            return f50845b;
        }
        if (audioDeviceInfo.getType() == 1) {
            return k6.J(4);
        }
        if (r1.c(audioDeviceInfo.getType())) {
            return b(audioDeviceInfo);
        }
        int i10 = Build.VERSION.SDK_INT;
        return (i10 < 31 || !r1.d(audioDeviceInfo.getType())) ? (i10 < 31 || !r1.e(audioDeviceInfo.getType())) ? (i10 < 31 || !r1.f(audioDeviceInfo.getType())) ? f50845b : e(audioDeviceInfo) : d(audioDeviceInfo) : c(audioDeviceInfo);
    }
}