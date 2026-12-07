package com.airbnb.lottie.compose;

import android.net.Uri;
import androidx.annotation.v0;
import androidx.compose.animation.core.z;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LottieCompositionSpec.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/airbnb/lottie/compose/l;", "", "a", "b", "c", "d", "e", "f", "Lcom/airbnb/lottie/compose/l$a;", "Lcom/airbnb/lottie/compose/l$b;", "Lcom/airbnb/lottie/compose/l$c;", "Lcom/airbnb/lottie/compose/l$d;", "Lcom/airbnb/lottie/compose/l$e;", "Lcom/airbnb/lottie/compose/l$f;", "lottie-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface l {

    /* JADX INFO: compiled from: LottieCompositionSpec.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u00002\u00020\u0001B\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0005J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\u0088\u0001\u0003\u0092\u0001\u00020\u0002ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lcom/airbnb/lottie/compose/l$a;", "Lcom/airbnb/lottie/compose/l;", "", "assetName", "b", "(Ljava/lang/String;)Ljava/lang/String;", "g", "", "f", "(Ljava/lang/String;)I", "", "other", "", "c", "(Ljava/lang/String;Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "lottie-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @JvmInline
    public static final class a implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final String f70175a;

        private /* synthetic */ a(String str) {
            this.f70175a = str;
        }

        public static final /* synthetic */ a a(String str) {
            return new a(str);
        }

        @qd.l
        public static String b(@qd.l String assetName) {
            Intrinsics.p(assetName, "assetName");
            return assetName;
        }

        public static boolean c(String str, Object obj) {
            return (obj instanceof a) && Intrinsics.g(str, ((a) obj).f70175a);
        }

        public static final boolean d(String str, String str2) {
            return Intrinsics.g(str, str2);
        }

        public static int f(String str) {
            return str.hashCode();
        }

        public static String g(String str) {
            return a0.c.a("Asset(assetName=", str, ')');
        }

        @qd.l
        public final String e() {
            return this.f70175a;
        }

        public boolean equals(Object obj) {
            return c(this.f70175a, obj);
        }

        public final /* synthetic */ String h() {
            return this.f70175a;
        }

        public int hashCode() {
            return this.f70175a.hashCode();
        }

        public String toString() {
            return g(this.f70175a);
        }
    }

    /* JADX INFO: compiled from: LottieCompositionSpec.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u00002\u00020\u0001B\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\u0088\u0001\u0003\u0092\u0001\u00020\u0002ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, d2 = {"Lcom/airbnb/lottie/compose/l$b;", "Lcom/airbnb/lottie/compose/l;", "Landroid/net/Uri;", "uri", "b", "(Landroid/net/Uri;)Landroid/net/Uri;", "", "g", "(Landroid/net/Uri;)Ljava/lang/String;", "", "f", "(Landroid/net/Uri;)I", "", "other", "", "c", "(Landroid/net/Uri;Ljava/lang/Object;)Z", "a", "Landroid/net/Uri;", "e", "()Landroid/net/Uri;", "lottie-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @JvmInline
    public static final class b implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Uri f70176a;

        private /* synthetic */ b(Uri uri) {
            this.f70176a = uri;
        }

        public static final /* synthetic */ b a(Uri uri) {
            return new b(uri);
        }

        @qd.l
        public static Uri b(@qd.l Uri uri) {
            Intrinsics.p(uri, "uri");
            return uri;
        }

        public static boolean c(Uri uri, Object obj) {
            return (obj instanceof b) && Intrinsics.g(uri, ((b) obj).f70176a);
        }

        public static final boolean d(Uri uri, Uri uri2) {
            return Intrinsics.g(uri, uri2);
        }

        public static int f(Uri uri) {
            return uri.hashCode();
        }

        public static String g(Uri uri) {
            return "ContentProvider(uri=" + uri + ')';
        }

        @qd.l
        public final Uri e() {
            return this.f70176a;
        }

        public boolean equals(Object obj) {
            return c(this.f70176a, obj);
        }

        public final /* synthetic */ Uri h() {
            return this.f70176a;
        }

        public int hashCode() {
            return this.f70176a.hashCode();
        }

        public String toString() {
            return g(this.f70176a);
        }
    }

    /* JADX INFO: compiled from: LottieCompositionSpec.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u00002\u00020\u0001B\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0005J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\u0088\u0001\u0003\u0092\u0001\u00020\u0002ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lcom/airbnb/lottie/compose/l$c;", "Lcom/airbnb/lottie/compose/l;", "", "fileName", "b", "(Ljava/lang/String;)Ljava/lang/String;", "g", "", "f", "(Ljava/lang/String;)I", "", "other", "", "c", "(Ljava/lang/String;Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "lottie-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @JvmInline
    public static final class c implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final String f70177a;

        private /* synthetic */ c(String str) {
            this.f70177a = str;
        }

        public static final /* synthetic */ c a(String str) {
            return new c(str);
        }

        @qd.l
        public static String b(@qd.l String fileName) {
            Intrinsics.p(fileName, "fileName");
            return fileName;
        }

        public static boolean c(String str, Object obj) {
            return (obj instanceof c) && Intrinsics.g(str, ((c) obj).f70177a);
        }

        public static final boolean d(String str, String str2) {
            return Intrinsics.g(str, str2);
        }

        public static int f(String str) {
            return str.hashCode();
        }

        public static String g(String str) {
            return a0.c.a("File(fileName=", str, ')');
        }

        @qd.l
        public final String e() {
            return this.f70177a;
        }

        public boolean equals(Object obj) {
            return c(this.f70177a, obj);
        }

        public final /* synthetic */ String h() {
            return this.f70177a;
        }

        public int hashCode() {
            return this.f70177a.hashCode();
        }

        public String toString() {
            return g(this.f70177a);
        }
    }

    /* JADX INFO: compiled from: LottieCompositionSpec.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u00002\u00020\u0001B\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0005J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\u0088\u0001\u0003\u0092\u0001\u00020\u0002ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lcom/airbnb/lottie/compose/l$d;", "Lcom/airbnb/lottie/compose/l;", "", "jsonString", "b", "(Ljava/lang/String;)Ljava/lang/String;", "g", "", "f", "(Ljava/lang/String;)I", "", "other", "", "c", "(Ljava/lang/String;Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "lottie-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @JvmInline
    public static final class d implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final String f70178a;

        private /* synthetic */ d(String str) {
            this.f70178a = str;
        }

        public static final /* synthetic */ d a(String str) {
            return new d(str);
        }

        @qd.l
        public static String b(@qd.l String jsonString) {
            Intrinsics.p(jsonString, "jsonString");
            return jsonString;
        }

        public static boolean c(String str, Object obj) {
            return (obj instanceof d) && Intrinsics.g(str, ((d) obj).f70178a);
        }

        public static final boolean d(String str, String str2) {
            return Intrinsics.g(str, str2);
        }

        public static int f(String str) {
            return str.hashCode();
        }

        public static String g(String str) {
            return a0.c.a("JsonString(jsonString=", str, ')');
        }

        @qd.l
        public final String e() {
            return this.f70178a;
        }

        public boolean equals(Object obj) {
            return c(this.f70178a, obj);
        }

        public final /* synthetic */ String h() {
            return this.f70178a;
        }

        public int hashCode() {
            return this.f70178a.hashCode();
        }

        public String toString() {
            return g(this.f70178a);
        }
    }

    /* JADX INFO: compiled from: LottieCompositionSpec.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u00002\u00020\u0001B\u0014\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\u0088\u0001\u0003\u0092\u0001\u00020\u0002ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lcom/airbnb/lottie/compose/l$e;", "Lcom/airbnb/lottie/compose/l;", "", "resId", "b", "(I)I", "", "g", "(I)Ljava/lang/String;", "f", "", "other", "", "c", "(ILjava/lang/Object;)Z", "a", "I", "e", "()I", "lottie-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @JvmInline
    public static final class e implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f70179a;

        private /* synthetic */ e(@v0 int i10) {
            this.f70179a = i10;
        }

        public static final /* synthetic */ e a(int i10) {
            return new e(i10);
        }

        public static int b(@v0 int i10) {
            return i10;
        }

        public static boolean c(int i10, Object obj) {
            return (obj instanceof e) && i10 == ((e) obj).f70179a;
        }

        public static final boolean d(int i10, int i11) {
            return i10 == i11;
        }

        public static int f(int i10) {
            return Integer.hashCode(i10);
        }

        public static String g(int i10) {
            return z.a("RawRes(resId=", i10, ')');
        }

        public final int e() {
            return this.f70179a;
        }

        public boolean equals(Object obj) {
            return c(this.f70179a, obj);
        }

        public final /* synthetic */ int h() {
            return this.f70179a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f70179a);
        }

        public String toString() {
            return g(this.f70179a);
        }
    }

    /* JADX INFO: compiled from: LottieCompositionSpec.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u00002\u00020\u0001B\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0005J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\u0088\u0001\u0003\u0092\u0001\u00020\u0002ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lcom/airbnb/lottie/compose/l$f;", "Lcom/airbnb/lottie/compose/l;", "", "url", "b", "(Ljava/lang/String;)Ljava/lang/String;", "g", "", "f", "(Ljava/lang/String;)I", "", "other", "", "c", "(Ljava/lang/String;Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "lottie-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @JvmInline
    public static final class f implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final String f70180a;

        private /* synthetic */ f(String str) {
            this.f70180a = str;
        }

        public static final /* synthetic */ f a(String str) {
            return new f(str);
        }

        @qd.l
        public static String b(@qd.l String url) {
            Intrinsics.p(url, "url");
            return url;
        }

        public static boolean c(String str, Object obj) {
            return (obj instanceof f) && Intrinsics.g(str, ((f) obj).f70180a);
        }

        public static final boolean d(String str, String str2) {
            return Intrinsics.g(str, str2);
        }

        public static int f(String str) {
            return str.hashCode();
        }

        public static String g(String str) {
            return a0.c.a("Url(url=", str, ')');
        }

        @qd.l
        public final String e() {
            return this.f70180a;
        }

        public boolean equals(Object obj) {
            return c(this.f70180a, obj);
        }

        public final /* synthetic */ String h() {
            return this.f70180a;
        }

        public int hashCode() {
            return this.f70180a.hashCode();
        }

        public String toString() {
            return g(this.f70180a);
        }
    }
}