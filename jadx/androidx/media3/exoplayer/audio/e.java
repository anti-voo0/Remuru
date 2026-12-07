package androidx.media3.exoplayer.audio;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import com.google.common.collect.k6;
import com.google.common.collect.m6;
import com.google.common.collect.mb;
import com.google.common.collect.y6;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: AudioCapabilities.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.m1
    static final int f50846e = 10;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.m1
    static final int f50847f = 48000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final k6<Integer> f50848g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final k6<Integer> f50849h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e f50850i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @SuppressLint({"InlinedApi"})
    private static final k6<Integer> f50851j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.m1
    static final m6<Integer, Integer> f50852k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f50853l = "external_surround_sound_enabled";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f50854m = "use_external_surround_sound_flag";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseArray<d> f50855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f50856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k6<Integer> f50857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k6<Integer> f50858d;

    /* JADX INFO: compiled from: AudioCapabilities.java */
    @androidx.annotation.x0(29)
    private static final class b {
        private b() {
        }

        public static k6<Integer> a(androidx.media3.common.h hVar) {
            k6.a aVarS = k6.s();
            mb<Integer> it = e.f50852k.keySet().iterator();
            while (it.hasNext()) {
                Integer next = it.next();
                int iIntValue = next.intValue();
                if (Build.VERSION.SDK_INT >= androidx.media3.common.util.r1.a0(iIntValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(e.f50847f).build(), hVar.d())) {
                    aVarS.j(next);
                }
            }
            aVarS.j(2);
            return aVarS.e();
        }

        public static int b(int i10, int i11, androidx.media3.common.h hVar) {
            for (int i12 = 10; i12 > 0; i12--) {
                int iD0 = androidx.media3.common.util.r1.d0(i12);
                if (iD0 != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i10).setSampleRate(i11).setChannelMask(iD0).build(), hVar.d())) {
                    return i12;
                }
            }
            return 0;
        }
    }

    /* JADX INFO: compiled from: AudioCapabilities.java */
    @androidx.annotation.x0(33)
    private static final class c {
        private c() {
        }

        public static e a(AudioManager audioManager, androidx.media3.common.h hVar, List<Integer> list, List<Integer> list2) {
            return new e(e.c(audioManager.getDirectProfilesForAttributes(hVar.d())), list, list2);
        }

        @androidx.annotation.q0
        public static AudioDeviceInfo b(AudioManager audioManager, androidx.media3.common.h hVar) {
            audioManager.getClass();
            List audioDevicesForAttributes = audioManager.getAudioDevicesForAttributes(hVar.d());
            if (audioDevicesForAttributes.isEmpty()) {
                return null;
            }
            return (AudioDeviceInfo) audioDevicesForAttributes.get(0);
        }
    }

    static {
        k6<Integer> k6VarJ = k6.J(12);
        f50848g = k6VarJ;
        k6<Integer> k6VarI = k6.I();
        f50849h = k6VarI;
        f50850i = new e(k6.J(d.f50859d), k6VarJ, k6VarI);
        f50851j = k6.O(2, 5, 6);
        m6.b bVar = new m6.b();
        bVar.i(5, 6);
        bVar.i(17, 6);
        bVar.i(7, 6);
        bVar.i(30, 10);
        bVar.i(18, 6);
        bVar.i(6, 8);
        bVar.i(8, 8);
        bVar.i(14, 8);
        f50852k = bVar.d();
    }

    private static boolean b() {
        String str = Build.MANUFACTURER;
        return str.equals("Amazon") || str.equals("Xiaomi");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"WrongConstant"})
    @androidx.annotation.x0(33)
    public static k6<d> c(List<AudioProfile> list) {
        HashMap map = new HashMap();
        map.put(2, new HashSet(com.google.common.primitives.l.c(12)));
        for (int i10 = 0; i10 < list.size(); i10++) {
            AudioProfile audioProfileA = androidx.media3.exoplayer.audio.a.a(list.get(i10));
            if (audioProfileA.getEncapsulationType() != 1) {
                int format = audioProfileA.getFormat();
                if (androidx.media3.common.util.r1.p1(format) || f50852k.containsKey(Integer.valueOf(format))) {
                    if (map.containsKey(Integer.valueOf(format))) {
                        Set set = (Set) map.get(Integer.valueOf(format));
                        set.getClass();
                        set.addAll(com.google.common.primitives.l.c(audioProfileA.getChannelMasks()));
                    } else {
                        map.put(Integer.valueOf(format), new HashSet(com.google.common.primitives.l.c(audioProfileA.getChannelMasks())));
                    }
                }
            }
        }
        k6.a aVarS = k6.s();
        for (Map.Entry entry : map.entrySet()) {
            aVarS.j(new d(((Integer) entry.getKey()).intValue(), (Set<Integer>) entry.getValue()));
        }
        return aVarS.e();
    }

    private static k6<d> d(@androidx.annotation.q0 int[] iArr, int i10) {
        k6.a aVarS = k6.s();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i11 : iArr) {
            aVarS.j(new d(i11, i10));
        }
        return aVarS.e();
    }

    @Deprecated
    public static e e(Context context) {
        return i(context, androidx.media3.common.h.f48100i, null, f50849h);
    }

    @Deprecated
    public static e f(Context context, androidx.media3.common.h hVar, @androidx.annotation.q0 AudioDeviceInfo audioDeviceInfo) {
        return i(context, hVar, audioDeviceInfo, f50849h);
    }

    public static e g(Context context, androidx.media3.common.h hVar, @androidx.annotation.q0 AudioDeviceInfo audioDeviceInfo, List<Integer> list) {
        return i(context, hVar, audioDeviceInfo, list);
    }

    @SuppressLint({"InlinedApi"})
    static e h(Context context, @androidx.annotation.q0 Intent intent, androidx.media3.common.h hVar, @androidx.annotation.q0 AudioDeviceInfo audioDeviceInfo, List<Integer> list) {
        AudioManager audioManagerC = androidx.media3.common.audio.m.c(context);
        if (audioDeviceInfo == null) {
            audioDeviceInfo = Build.VERSION.SDK_INT >= 33 ? c.b(audioManagerC, hVar) : null;
        }
        k6<Integer> k6VarG = audioDeviceInfo != null ? d2.g(audioDeviceInfo) : f50848g;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33 && (androidx.media3.common.util.r1.y1(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            return c.a(audioManagerC, hVar, k6VarG, list);
        }
        if (q(audioManagerC, audioDeviceInfo)) {
            return new e(k6.J(d.f50859d), k6VarG, list);
        }
        y6.a aVar = new y6.a();
        aVar.a(2);
        if (i10 >= 29 && (androidx.media3.common.util.r1.y1(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            aVar.c(b.a(hVar));
            return new e(d(com.google.common.primitives.l.E(aVar.e()), 10), k6VarG, list);
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z10 = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if ((z10 || b()) && Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            aVar.c(f50851j);
        }
        if (intent == null || z10 || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new e(d(com.google.common.primitives.l.E(aVar.e()), 10), k6VarG, list);
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            aVar.c(com.google.common.primitives.l.c(intArrayExtra));
        }
        return new e(d(com.google.common.primitives.l.E(aVar.e()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)), k6VarG, list);
    }

    @SuppressLint({"UnprotectedReceiver"})
    static e i(Context context, androidx.media3.common.h hVar, @androidx.annotation.q0 AudioDeviceInfo audioDeviceInfo, List<Integer> list) {
        return h(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), hVar, audioDeviceInfo, list);
    }

    private static int j(int i10) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 <= 28) {
            if (i10 == 7) {
                i10 = 8;
            } else if (i10 == 3 || i10 == 4 || i10 == 5) {
                i10 = 6;
            }
        }
        if (i11 <= 26 && "fugu".equals(Build.DEVICE) && i10 == 1) {
            i10 = 2;
        }
        return androidx.media3.common.util.r1.d0(i10);
    }

    @androidx.annotation.q0
    static Uri m() {
        if (b()) {
            return Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        return null;
    }

    private static boolean q(AudioManager audioManager, @androidx.annotation.q0 AudioDeviceInfo audioDeviceInfo) {
        AudioDeviceInfo[] devices;
        if (audioDeviceInfo == null) {
            audioManager.getClass();
            devices = audioManager.getDevices(2);
        } else {
            devices = new AudioDeviceInfo[]{audioDeviceInfo};
        }
        for (AudioDeviceInfo audioDeviceInfo2 : devices) {
            if (r1.a(audioDeviceInfo2.getType())) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return androidx.media3.common.util.r1.B(this.f50855a, eVar.f50855a) && this.f50856b == eVar.f50856b && Objects.equals(this.f50857c, eVar.f50857c) && Objects.equals(this.f50858d, eVar.f50858d);
    }

    public int hashCode() {
        return Objects.hashCode(this.f50858d) + ((Objects.hashCode(this.f50857c) + ((androidx.media3.common.util.r1.C(this.f50855a) + (this.f50856b * 31)) * 31)) * 31);
    }

    @androidx.annotation.q0
    @Deprecated
    public Pair<Integer, Integer> k(androidx.media3.common.m0 m0Var) {
        return l(m0Var, androidx.media3.common.h.f48100i);
    }

    @androidx.annotation.q0
    public Pair<Integer, Integer> l(androidx.media3.common.m0 m0Var, androidx.media3.common.h hVar) {
        String str = m0Var.f48328p;
        str.getClass();
        int iG = androidx.media3.common.h1.g(str, m0Var.f48323k);
        if (!f50852k.containsKey(Integer.valueOf(iG))) {
            return null;
        }
        if (iG == 18 && !androidx.media3.common.util.r1.z(this.f50855a, 18)) {
            iG = 6;
        } else if ((iG == 8 && !androidx.media3.common.util.r1.z(this.f50855a, 8)) || (iG == 30 && !androidx.media3.common.util.r1.z(this.f50855a, 30))) {
            iG = 7;
        }
        if (!androidx.media3.common.util.r1.z(this.f50855a, iG)) {
            return null;
        }
        d dVar = this.f50855a.get(iG);
        dVar.getClass();
        int iB = m0Var.H;
        if (iB == -1 || iG == 18) {
            int i10 = m0Var.I;
            if (i10 == -1) {
                i10 = f50847f;
            }
            iB = dVar.b(i10, hVar);
        } else if (!m0Var.f48328p.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
            if (!dVar.c(iB)) {
                return null;
            }
        } else if (iB > 10) {
            return null;
        }
        int iJ = j(iB);
        if (iJ == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iG), Integer.valueOf(iJ));
    }

    public int n() {
        return this.f50856b;
    }

    public k6<Integer> o() {
        return this.f50858d;
    }

    public k6<Integer> p() {
        return this.f50857c;
    }

    @Deprecated
    public boolean r(androidx.media3.common.m0 m0Var) {
        return s(m0Var, androidx.media3.common.h.f48100i);
    }

    public boolean s(androidx.media3.common.m0 m0Var, androidx.media3.common.h hVar) {
        return l(m0Var, hVar) != null;
    }

    public boolean t(int i10) {
        return androidx.media3.common.util.r1.z(this.f50855a, i10);
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f50856b + ", audioProfiles=" + this.f50855a + ", speakerLayoutChannelMasks=" + this.f50857c + ", spatializerChannelMasks=" + this.f50858d + "]";
    }

    @Deprecated
    public e(@androidx.annotation.q0 int[] iArr, int i10) {
        this(d(iArr, i10), f50848g, f50849h);
    }

    @androidx.annotation.m1
    e(@androidx.annotation.q0 int[] iArr, int i10, List<Integer> list, List<Integer> list2) {
        this(d(iArr, i10), list, list2);
    }

    /* JADX INFO: compiled from: AudioCapabilities.java */
    private static final class d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final d f50859d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f50860a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f50861b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        private final y6<Integer> f50862c;

        static {
            f50859d = Build.VERSION.SDK_INT >= 33 ? new d(2, a(10)) : new d(2, 10);
        }

        @androidx.annotation.x0(33)
        public d(int i10, Set<Integer> set) {
            this.f50860a = i10;
            y6<Integer> y6VarB = y6.B(set);
            this.f50862c = y6VarB;
            mb<Integer> it = y6VarB.iterator();
            int iMax = 0;
            while (it.hasNext()) {
                iMax = Math.max(iMax, Integer.bitCount(it.next().intValue()));
            }
            this.f50861b = iMax;
        }

        private static y6<Integer> a(int i10) {
            y6.a aVar = new y6.a();
            for (int i11 = 1; i11 <= i10; i11++) {
                aVar.a(Integer.valueOf(androidx.media3.common.util.r1.d0(i11)));
            }
            return aVar.e();
        }

        public int b(int i10, androidx.media3.common.h hVar) {
            if (this.f50862c != null) {
                return this.f50861b;
            }
            if (Build.VERSION.SDK_INT >= 29) {
                return b.b(this.f50860a, i10, hVar);
            }
            Integer num = e.f50852k.get(Integer.valueOf(this.f50860a));
            return (num != null ? num : 0).intValue();
        }

        public boolean c(int i10) {
            if (this.f50862c == null) {
                return i10 <= this.f50861b;
            }
            int iD0 = androidx.media3.common.util.r1.d0(i10);
            if (iD0 == 0) {
                return false;
            }
            return this.f50862c.contains(Integer.valueOf(iD0));
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f50860a == dVar.f50860a && this.f50861b == dVar.f50861b && Objects.equals(this.f50862c, dVar.f50862c);
        }

        public int hashCode() {
            int i10 = ((this.f50860a * 31) + this.f50861b) * 31;
            y6<Integer> y6Var = this.f50862c;
            return i10 + (y6Var == null ? 0 : y6Var.hashCode());
        }

        public String toString() {
            return "AudioProfile[format=" + this.f50860a + ", maxChannelCount=" + this.f50861b + ", channelMasks=" + this.f50862c + "]";
        }

        public d(int i10, int i11) {
            this.f50860a = i10;
            this.f50861b = i11;
            this.f50862c = null;
        }
    }

    private e(List<d> list, List<Integer> list2, List<Integer> list3) {
        this.f50855a = new SparseArray<>();
        for (int i10 = 0; i10 < list.size(); i10++) {
            d dVar = list.get(i10);
            this.f50855a.put(dVar.f50860a, dVar);
        }
        int iMax = 0;
        for (int i11 = 0; i11 < this.f50855a.size(); i11++) {
            iMax = Math.max(iMax, this.f50855a.valueAt(i11).f50861b);
        }
        this.f50856b = iMax;
        this.f50857c = k6.z(list2);
        this.f50858d = k6.z(list3);
    }
}