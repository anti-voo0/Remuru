package net.time4j.tz.spi;

import androidx.camera.camera2.internal.q2;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import net.time4j.l0;
import net.time4j.tz.m;
import net.time4j.tz.r;
import net.time4j.tz.s;

/* JADX INFO: compiled from: TimezoneRepositoryProviderSPI.java */
/* JADX INFO: loaded from: classes7.dex */
public class a implements r, net.time4j.scale.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f114402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f114403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, byte[]> f114404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, String> f114405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l0 f114406e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<net.time4j.base.a, Integer> f114407f;

    /* JADX WARN: Removed duplicated region for block: B:77:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01e6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0203 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a() throws Throwable {
        InputStream inputStream;
        String string;
        IllegalStateException illegalStateException;
        URI uriF;
        InputStream inputStream2;
        String str = "";
        l0 l0VarX1 = (l0) l0.Y0().n0();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        boolean z10 = System.getProperty("net.time4j.scale.leapseconds.path") != null;
        if (z10) {
            this.f114407f = Collections.EMPTY_MAP;
        } else {
            this.f114407f = new LinkedHashMap(50);
        }
        String property = System.getProperty("net.time4j.tz.repository.path");
        String property2 = System.getProperty("net.time4j.tz.repository.version");
        String strA = property2 == null ? "tzdata.repository" : android.support.v4.media.d.a("tzdata", property2, ".repository");
        try {
            String str2 = "tzrepo/" + strA;
            if (property != null) {
                File file = new File(property, strA);
                if (!file.isAbsolute()) {
                    uriF = net.time4j.base.d.c().f("tzdata", m(), file.toString());
                } else {
                    if (!file.exists()) {
                        throw new FileNotFoundException("Path to tz-repository not found: " + file);
                    }
                    uriF = file.toURI();
                }
            } else {
                uriF = net.time4j.base.d.c().f("tzdata", m(), str2);
            }
            if (uriF != null) {
                inputStream2 = net.time4j.base.d.c().e(uriF, true);
                try {
                    try {
                        string = uriF.toString();
                    } catch (Throwable th) {
                        th = th;
                        inputStream = inputStream2;
                        if (inputStream != null) {
                        }
                        throw th;
                    }
                } catch (IOException e10) {
                    e = e10;
                    string = "";
                    inputStream = inputStream2;
                    try {
                        IllegalStateException illegalStateException2 = new IllegalStateException("[ERROR] TZ-repository not available. => " + e.getMessage(), e);
                        if (inputStream != null) {
                        }
                        illegalStateException = illegalStateException2;
                        if (illegalStateException != null) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th;
                    }
                }
            } else {
                string = "";
                inputStream2 = null;
            }
            if (inputStream2 == null) {
                try {
                    URL resource = m().getClassLoader().getResource(str2);
                    if (resource == null) {
                        throw new FileNotFoundException("Classloader cannot access tz-repository: " + str2);
                    }
                    URLConnection uRLConnectionOpenConnection = resource.openConnection();
                    uRLConnectionOpenConnection.setUseCaches(false);
                    uRLConnectionOpenConnection.connect();
                    inputStream2 = uRLConnectionOpenConnection.getInputStream();
                    string = resource.toString();
                } catch (IOException e11) {
                    e = e11;
                    inputStream = inputStream2;
                    IllegalStateException illegalStateException22 = new IllegalStateException("[ERROR] TZ-repository not available. => " + e.getMessage(), e);
                    if (inputStream != null) {
                    }
                    illegalStateException = illegalStateException22;
                    if (illegalStateException != null) {
                    }
                }
            }
            try {
                DataInputStream dataInputStream = new DataInputStream(inputStream2);
                j(dataInputStream, string);
                String utf = dataInputStream.readUTF();
                int i10 = dataInputStream.readInt();
                ArrayList arrayList = new ArrayList(i10);
                int i11 = 0;
                while (i11 < i10) {
                    String utf2 = dataInputStream.readUTF();
                    int i12 = dataInputStream.readInt();
                    byte[] bArr = new byte[i12];
                    String str3 = string;
                    String str4 = utf;
                    int i13 = 0;
                    do {
                        try {
                            i13 += dataInputStream.read(bArr, i13, i12 - i13);
                            if (i13 == -1) {
                                throw new EOFException("Incomplete data: " + utf2);
                            }
                        } catch (IOException e12) {
                            e = e12;
                            inputStream = inputStream2;
                            string = str3;
                            IllegalStateException illegalStateException222 = new IllegalStateException("[ERROR] TZ-repository not available. => " + e.getMessage(), e);
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException unused2) {
                                }
                            }
                            illegalStateException = illegalStateException222;
                            if (illegalStateException != null) {
                            }
                        }
                    } while (i12 > i13);
                    arrayList.add(utf2);
                    map.put(utf2, bArr);
                    i11++;
                    string = str3;
                    utf = str4;
                }
                String str5 = string;
                String str6 = utf;
                short s10 = dataInputStream.readShort();
                for (int i14 = 0; i14 < s10; i14++) {
                    map2.put(dataInputStream.readUTF(), (String) arrayList.get(dataInputStream.readShort()));
                }
                if (!z10) {
                    short s11 = dataInputStream.readShort();
                    for (int i15 = 0; i15 < s11; i15++) {
                        this.f114407f.put(l0.x1(dataInputStream.readShort(), dataInputStream.readByte(), dataInputStream.readByte()), Integer.valueOf(dataInputStream.readByte()));
                    }
                    l0VarX1 = l0.x1(dataInputStream.readShort(), dataInputStream.readByte(), dataInputStream.readByte());
                }
                if (inputStream2 != null) {
                    try {
                        inputStream2.close();
                    } catch (IOException unused3) {
                    }
                }
                string = str5;
                str = str6;
                illegalStateException = null;
            } catch (IOException e13) {
                e = e13;
                inputStream = inputStream2;
                IllegalStateException illegalStateException2222 = new IllegalStateException("[ERROR] TZ-repository not available. => " + e.getMessage(), e);
                if (inputStream != null) {
                }
                illegalStateException = illegalStateException2222;
                if (illegalStateException != null) {
                }
            }
        } catch (IOException e14) {
            e = e14;
            string = "";
            inputStream = null;
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
        }
        if (illegalStateException != null) {
            throw illegalStateException;
        }
        this.f114402a = str;
        this.f114403b = string;
        this.f114404c = Collections.unmodifiableMap(map);
        this.f114405d = Collections.unmodifiableMap(map2);
        this.f114406e = l0VarX1;
    }

    private static void j(DataInputStream dataInputStream, String str) throws IOException {
        byte b10 = dataInputStream.readByte();
        byte b11 = dataInputStream.readByte();
        byte b12 = dataInputStream.readByte();
        byte b13 = dataInputStream.readByte();
        byte b14 = dataInputStream.readByte();
        byte b15 = dataInputStream.readByte();
        if (b10 != 116 || b11 != 122 || b12 != 114 || b13 != 101 || b14 != 112 || b15 != 111) {
            throw new IOException(q2.a("Invalid tz-repository: ", str));
        }
    }

    private static Class<?> m() {
        if (!Boolean.getBoolean("test.environment")) {
            return a.class;
        }
        try {
            return Class.forName("net.time4j.tz.spi.RepositoryTest");
        } catch (ClassNotFoundException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // net.time4j.tz.r
    public s a() {
        return null;
    }

    @Override // net.time4j.scale.c
    public boolean b() {
        return !this.f114407f.isEmpty();
    }

    @Override // net.time4j.tz.r
    public String d() {
        return "";
    }

    @Override // net.time4j.tz.r
    public String e() {
        return this.f114403b;
    }

    @Override // net.time4j.tz.r
    public Map<String, String> f() {
        return this.f114405d;
    }

    @Override // net.time4j.tz.r
    public String getName() {
        return "TZDB";
    }

    @Override // net.time4j.tz.r
    public String getVersion() {
        return this.f114402a;
    }

    @Override // net.time4j.tz.r
    public Set<String> h() {
        return this.f114404c.keySet();
    }

    @Override // net.time4j.scale.c
    public Map<net.time4j.base.a, Integer> i() {
        return Collections.unmodifiableMap(this.f114407f);
    }

    @Override // net.time4j.scale.c
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public l0 g(int i10, int i11, int i12) {
        return l0.x1(i10, i11, i12);
    }

    @Override // net.time4j.scale.c
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public l0 c() {
        return this.f114406e;
    }

    @Override // net.time4j.tz.r
    public m load(String str) {
        try {
            byte[] bArr = this.f114404c.get(str);
            if (bArr != null) {
                return (m) new ObjectInputStream(new ByteArrayInputStream(bArr)).readObject();
            }
            return null;
        } catch (IOException e10) {
            e10.printStackTrace();
            return null;
        } catch (ClassNotFoundException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public String toString() {
        return android.support.v4.media.c.a(new StringBuilder("TZ-REPOSITORY("), this.f114402a, ")");
    }
}