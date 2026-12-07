package com.google.firebase.crashlytics.internal.persistence;

import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.firebase.crashlytics.internal.common.o;
import com.google.firebase.crashlytics.internal.common.x;
import com.google.firebase.crashlytics.internal.metadata.n;
import com.google.firebase.crashlytics.internal.model.g0;
import com.google.firebase.crashlytics.internal.settings.j;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: CrashlyticsReportPersistence.java */
/* JADX INFO: loaded from: classes5.dex */
public class e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f89186f = 8;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f89190j = 10;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicInteger f89198a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f89199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j f89200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o f89201d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f89187g = "report";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f89188h = "start-time";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f89189i = "event";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f89191k = "%010d";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f89193m = "_";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f89194n = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Charset f89185e = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f89192l = 15;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final com.google.firebase.crashlytics.internal.model.serialization.j f89195o = new com.google.firebase.crashlytics.internal.model.serialization.j();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Comparator<? super File> f89196p = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final FilenameFilter f89197q = new b();

    public e(g gVar, j jVar, o oVar) {
        this.f89199b = gVar;
        this.f89200c = jVar;
        this.f89201d = oVar;
    }

    private void A(@o0 File file, @o0 g0.e eVar, @o0 String str, g0.a aVar) {
        String strD = this.f89201d.d(str);
        try {
            com.google.firebase.crashlytics.internal.model.serialization.j jVar = f89195o;
            E(this.f89199b.j(str), jVar.O(jVar.N(z(file)).v(eVar).r(aVar).q(strD)));
        } catch (IOException e10) {
            com.google.firebase.crashlytics.internal.g.f().n("Could not synthesize final native report file for " + file, e10);
        }
    }

    private void B(String str, long j10) {
        boolean z10;
        List<File> listS = this.f89199b.s(str, f89197q);
        if (listS.isEmpty()) {
            com.google.firebase.crashlytics.internal.g.f().k("Session " + str + " has no events.");
            return;
        }
        Collections.sort(listS);
        ArrayList arrayList = new ArrayList();
        loop0: while (true) {
            z10 = false;
            for (File file : listS) {
                try {
                    arrayList.add(f89195o.l(z(file)));
                } catch (IOException e10) {
                    com.google.firebase.crashlytics.internal.g.f().n("Could not add event to report for " + file, e10);
                }
                if (z10 || s(file.getName())) {
                    z10 = true;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            C(this.f89199b.r(str, "report"), arrayList, j10, z10, n.k(str, this.f89199b), this.f89201d.d(str));
        } else {
            com.google.firebase.crashlytics.internal.g.f().m("Could not parse event files for session " + str);
        }
    }

    private void C(@o0 File file, @o0 List<g0.f.d> list, long j10, boolean z10, @q0 String str, @q0 String str2) {
        try {
            com.google.firebase.crashlytics.internal.model.serialization.j jVar = f89195o;
            g0 g0VarS = jVar.N(z(file)).x(j10, z10, str).q(str2).s(list);
            g0.f fVarN = g0VarS.n();
            if (fVarN == null) {
                return;
            }
            com.google.firebase.crashlytics.internal.g.f().b("appQualitySessionId: " + str2);
            E(z10 ? this.f89199b.m(fVarN.i()) : this.f89199b.o(fVarN.i()), jVar.O(g0VarS));
        } catch (IOException e10) {
            com.google.firebase.crashlytics.internal.g.f().n("Could not synthesize final report file for " + file, e10);
        }
    }

    private int D(String str, int i10) {
        List<File> listS = this.f89199b.s(str, new c());
        Collections.sort(listS, new d());
        return f(listS, i10);
    }

    private static void E(File file, String str) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f89185e);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static void F(File file, String str, long j10) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f89185e);
        try {
            outputStreamWriter.write(str);
            file.setLastModified(j10 * 1000);
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private SortedSet<String> e(@q0 String str) {
        this.f89199b.d();
        SortedSet<String> sortedSetP = p();
        if (str != null) {
            sortedSetP.remove(str);
        }
        if (sortedSetP.size() > 8) {
            while (sortedSetP.size() > 8) {
                String strLast = sortedSetP.last();
                com.google.firebase.crashlytics.internal.g.f().b("Removing session over cap: " + strLast);
                this.f89199b.f(strLast);
                sortedSetP.remove(strLast);
            }
        }
        return sortedSetP;
    }

    private static int f(List<File> list, int i10) {
        int size = list.size();
        for (File file : list) {
            if (size <= i10) {
                break;
            }
            g.v(file);
            size--;
        }
        return size;
    }

    private void g() {
        int i10 = this.f89200c.a().f89270a.f89282b;
        ArrayList arrayList = (ArrayList) n();
        int size = arrayList.size();
        if (size <= i10) {
            return;
        }
        Iterator it = arrayList.subList(i10, size).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    private static long h(long j10) {
        return j10 * 1000;
    }

    private void j(List<File> list) {
        Iterator<File> it = list.iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
    }

    @o0
    private static String m(int i10, boolean z10) {
        return android.support.v4.media.d.a("event", String.format(Locale.US, "%010d", Integer.valueOf(i10)), z10 ? "_" : "");
    }

    private List<File> n() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f89199b.n());
        arrayList.addAll(this.f89199b.k());
        Comparator<? super File> comparator = f89196p;
        Collections.sort(arrayList, comparator);
        List<File> listP = this.f89199b.p();
        Collections.sort(listP, comparator);
        arrayList.addAll(listP);
        return arrayList;
    }

    @o0
    private static String o(@o0 String str) {
        return str.substring(0, f89192l);
    }

    private static boolean s(@o0 String str) {
        return str.startsWith("event") && str.endsWith("_");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean t(@o0 File file, @o0 String str) {
        return str.startsWith("event") && !str.endsWith("_");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int v(@o0 File file, @o0 File file2) {
        return o(file.getName()).compareTo(o(file2.getName()));
    }

    @o0
    private static String z(@o0 File file) throws IOException {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i10 = fileInputStream.read(bArr);
                if (i10 <= 0) {
                    String str = new String(byteArrayOutputStream.toByteArray(), f89185e);
                    fileInputStream.close();
                    return str;
                }
                byteArrayOutputStream.write(bArr, 0, i10);
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    public void i() {
        j(this.f89199b.p());
        j(this.f89199b.n());
        j(this.f89199b.k());
    }

    public void k(@q0 String str, long j10) {
        for (String str2 : e(str)) {
            com.google.firebase.crashlytics.internal.g.f().k("Finalizing report for session " + str2);
            B(str2, j10);
            this.f89199b.f(str2);
        }
        g();
    }

    public void l(String str, g0.e eVar, g0.a aVar) {
        File fileR = this.f89199b.r(str, "report");
        com.google.firebase.crashlytics.internal.g.f().b("Writing native session report for " + str + " to file: " + fileR);
        A(fileR, eVar, str, aVar);
    }

    public SortedSet<String> p() {
        return new TreeSet(this.f89199b.g()).descendingSet();
    }

    public long q(String str) {
        return this.f89199b.r(str, "start-time").lastModified();
    }

    public boolean r() {
        return (this.f89199b.p().isEmpty() && this.f89199b.n().isEmpty() && this.f89199b.k().isEmpty()) ? false : true;
    }

    @o0
    public List<x> u() {
        List<File> listN = n();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) listN;
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList2.get(i10);
            i10++;
            File file = (File) obj;
            try {
                arrayList.add(x.a(f89195o.N(z(file)), file.getName(), file));
            } catch (IOException e10) {
                com.google.firebase.crashlytics.internal.g.f().n("Could not load report file " + file + "; deleting", e10);
                file.delete();
            }
        }
        return arrayList;
    }

    public void w(@o0 g0.f.d dVar, @o0 String str) {
        x(dVar, str, false);
    }

    public void x(@o0 g0.f.d dVar, @o0 String str, boolean z10) {
        int i10 = this.f89200c.a().f89270a.f89281a;
        try {
            E(this.f89199b.r(str, m(this.f89198a.getAndIncrement(), z10)), f89195o.m(dVar));
        } catch (IOException e10) {
            com.google.firebase.crashlytics.internal.g.f().n("Could not persist event for session " + str, e10);
        }
        D(str, i10);
    }

    public void y(@o0 g0 g0Var) {
        g0.f fVarN = g0Var.n();
        if (fVarN == null) {
            com.google.firebase.crashlytics.internal.g.f().b("Could not get session for report");
            return;
        }
        String strI = fVarN.i();
        try {
            E(this.f89199b.r(strI, "report"), f89195o.O(g0Var));
            F(this.f89199b.r(strI, "start-time"), "", fVarN.l());
        } catch (IOException e10) {
            com.google.firebase.crashlytics.internal.g.f().c("Could not persist report for session " + strI, e10);
        }
    }
}