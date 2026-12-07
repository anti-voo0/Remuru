package org.jsoup;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Path;
import org.jsoup.nodes.f;
import org.jsoup.parser.r;

/* JADX INFO: compiled from: Jsoup.java */
/* JADX INFO: loaded from: classes7.dex */
public class b {
    private b() {
    }

    public static String a(String str, String str2, org.jsoup.safety.b bVar) {
        if (str2.isEmpty() && bVar.m()) {
            str2 = "https://dummy.example/";
        }
        return new org.jsoup.safety.a(bVar).c(r.j(str, str2)).m4().N2();
    }

    public static String b(String str, String str2, org.jsoup.safety.b bVar, f.a aVar) {
        f fVarC = new org.jsoup.safety.a(bVar).c(r.j(str, str2));
        fVarC.G4(aVar);
        return fVarC.m4().N2();
    }

    public static String c(String str, org.jsoup.safety.b bVar) {
        return a(str, "", bVar);
    }

    public static a d(String str) {
        return org.jsoup.helper.d.R(str);
    }

    public static boolean e(String str, org.jsoup.safety.b bVar) {
        return new org.jsoup.safety.a(bVar).g(str);
    }

    public static a f() {
        return new org.jsoup.helper.d();
    }

    public static f g(File file) throws IOException {
        return org.jsoup.helper.c.f(file, null, file.getAbsolutePath());
    }

    public static f h(File file, String str) throws IOException {
        return org.jsoup.helper.c.f(file, str, file.getAbsolutePath());
    }

    public static f i(File file, String str, String str2) throws IOException {
        return org.jsoup.helper.c.f(file, str, str2);
    }

    public static f j(File file, String str, String str2, r rVar) throws IOException {
        return org.jsoup.helper.c.g(file, str, str2, rVar);
    }

    public static f k(InputStream inputStream, String str, String str2) throws IOException {
        return org.jsoup.helper.c.h(inputStream, str, str2);
    }

    public static f l(InputStream inputStream, String str, String str2, r rVar) throws IOException {
        return org.jsoup.helper.c.i(inputStream, str, str2, rVar);
    }

    public static f m(String str) {
        return r.i(str, "");
    }

    public static f n(String str, String str2) {
        return r.i(str, str2);
    }

    public static f o(String str, String str2, r rVar) {
        return rVar.p(str, str2);
    }

    public static f p(String str, r rVar) {
        return rVar.p(str, "");
    }

    public static f q(URL url, int i10) throws IOException {
        org.jsoup.helper.d dVar = (org.jsoup.helper.d) org.jsoup.helper.d.S(url);
        dVar.e(i10);
        return dVar.get();
    }

    public static f r(Path path) throws IOException {
        return org.jsoup.helper.c.j(path, null, path.toAbsolutePath().toString());
    }

    public static f s(Path path, String str) throws IOException {
        return org.jsoup.helper.c.j(path, str, path.toAbsolutePath().toString());
    }

    public static f t(Path path, String str, String str2) throws IOException {
        return org.jsoup.helper.c.j(path, str, str2);
    }

    public static f u(Path path, String str, String str2, r rVar) throws IOException {
        return org.jsoup.helper.c.k(path, str, str2, rVar);
    }

    public static f v(String str) {
        return r.j(str, "");
    }

    public static f w(String str, String str2) {
        return r.j(str, str2);
    }
}