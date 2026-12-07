package okhttp3;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.text.StringsKt;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: compiled from: Headers.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0006\u0018\u0000 \u00122\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u00022\u0012B\u0017\b\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\b\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0016J\u0013\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b2\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\"\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020!H\u0096\u0002¢\u0006\u0004\b\"\u0010#J\r\u0010%\u001a\u00020$¢\u0006\u0004\b%\u0010&J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010'H\u0096\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0011H\u0016¢\u0006\u0004\b,\u0010\u0013J\u000f\u0010-\u001a\u00020\u0003H\u0016¢\u0006\u0004\b-\u0010.J\u001f\u00100\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u001b0/¢\u0006\u0004\b0\u00101R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0011\u00104\u001a\u00020\u00118G¢\u0006\u0006\u001a\u0004\b4\u0010\u0013¨\u00065"}, d2 = {"Lokhttp3/u;", "", "Lkotlin/Pair;", "", "", "namesAndValues", "<init>", "([Ljava/lang/String;)V", "name", "e", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/util/Date;", "i", "(Ljava/lang/String;)Ljava/util/Date;", "Ljava/time/Instant;", "j", "(Ljava/lang/String;)Ljava/time/Instant;", "", "b", "()I", "index", "l", "(I)Ljava/lang/String;", "s", "", "names", "()Ljava/util/Set;", "", "t", "(Ljava/lang/String;)Ljava/util/List;", "", "c", "()J", "", "iterator", "()Ljava/util/Iterator;", "Lokhttp3/u$a;", "m", "()Lokhttp3/u$a;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "()Ljava/lang/String;", "", "q", "()Ljava/util/Map;", "a", "[Ljava/lang/String;", "size", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class u implements Iterable<Pair<? extends String, ? extends String>>, KMappedMarker {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final b f115627b = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String[] f115628a;

    /* JADX INFO: compiled from: Headers.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J \u0010\u0018\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0012H\u0086\u0002¢\u0006\u0004\b\u0018\u0010\u0014J \u0010\u0019\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0015H\u0087\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u001a\u0010\fJ\u0015\u0010\u001b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u0007J \u0010\u001c\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u001c\u0010\fJ\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u000e¢\u0006\u0004\b\u001f\u0010 R \u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040!8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lokhttp3/u$a;", "", "<init>", "()V", "", "line", "f", "(Ljava/lang/String;)Lokhttp3/u$a;", "a", "name", "value", "b", "(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/u$a;", "h", "Lokhttp3/u;", "headers", "e", "(Lokhttp3/u;)Lokhttp3/u$a;", "Ljava/util/Date;", "d", "(Ljava/lang/String;Ljava/util/Date;)Lokhttp3/u$a;", "Ljava/time/Instant;", "c", "(Ljava/lang/String;Ljava/time/Instant;)Lokhttp3/u$a;", "o", "n", "g", "l", "m", "j", "(Ljava/lang/String;)Ljava/lang/String;", "i", "()Lokhttp3/u;", "", "Ljava/util/List;", "k", "()Ljava/util/List;", "namesAndValues", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHeaders.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Headers.kt\nokhttp3/Headers$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,458:1\n1#2:459\n37#3,2:460\n*S KotlinDebug\n*F\n+ 1 Headers.kt\nokhttp3/Headers$Builder\n*L\n359#1:460,2\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final List<String> f115629a = new ArrayList(20);

        @qd.l
        public final a a(@qd.l String line) {
            Intrinsics.p(line, "line");
            int iI3 = StringsKt.I3(line, ':', 0, false, 6, null);
            if (iI3 == -1) {
                throw new IllegalArgumentException("Unexpected header: ".concat(line).toString());
            }
            String strSubstring = line.substring(0, iI3);
            Intrinsics.o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            String string = StringsKt.b6(strSubstring).toString();
            String strSubstring2 = line.substring(iI3 + 1);
            Intrinsics.o(strSubstring2, "this as java.lang.String).substring(startIndex)");
            b(string, strSubstring2);
            return this;
        }

        @qd.l
        public final a b(@qd.l String name, @qd.l String value) {
            Intrinsics.p(name, "name");
            Intrinsics.p(value, "value");
            b bVar = u.f115627b;
            bVar.f(name);
            bVar.g(value, name);
            g(name, value);
            return this;
        }

        @qd.l
        @IgnoreJRERequirement
        public final a c(@qd.l String name, @qd.l Instant value) {
            Intrinsics.p(name, "name");
            Intrinsics.p(value, "value");
            d(name, new Date(value.toEpochMilli()));
            return this;
        }

        @qd.l
        public final a d(@qd.l String name, @qd.l Date value) {
            Intrinsics.p(name, "name");
            Intrinsics.p(value, "value");
            b(name, okhttp3.internal.http.c.b(value));
            return this;
        }

        @qd.l
        public final a e(@qd.l u headers) {
            Intrinsics.p(headers, "headers");
            int size = headers.size();
            for (int i10 = 0; i10 < size; i10++) {
                g(headers.l(i10), headers.s(i10));
            }
            return this;
        }

        @qd.l
        public final a f(@qd.l String line) {
            Intrinsics.p(line, "line");
            int iI3 = StringsKt.I3(line, ':', 1, false, 4, null);
            if (iI3 != -1) {
                String strSubstring = line.substring(0, iI3);
                Intrinsics.o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                String strSubstring2 = line.substring(iI3 + 1);
                Intrinsics.o(strSubstring2, "this as java.lang.String).substring(startIndex)");
                g(strSubstring, strSubstring2);
                return this;
            }
            if (line.charAt(0) != ':') {
                g("", line);
                return this;
            }
            String strSubstring3 = line.substring(1);
            Intrinsics.o(strSubstring3, "this as java.lang.String).substring(startIndex)");
            g("", strSubstring3);
            return this;
        }

        @qd.l
        public final a g(@qd.l String name, @qd.l String value) {
            Intrinsics.p(name, "name");
            Intrinsics.p(value, "value");
            this.f115629a.add(name);
            this.f115629a.add(StringsKt.b6(value).toString());
            return this;
        }

        @qd.l
        public final a h(@qd.l String name, @qd.l String value) {
            Intrinsics.p(name, "name");
            Intrinsics.p(value, "value");
            u.f115627b.f(name);
            g(name, value);
            return this;
        }

        @qd.l
        public final u i() {
            return new u((String[]) this.f115629a.toArray(new String[0]), null);
        }

        @qd.m
        public final String j(@qd.l String name) {
            Intrinsics.p(name, "name");
            int size = this.f115629a.size() - 2;
            int iC = ProgressionUtilKt.c(size, 0, -2);
            if (iC > size) {
                return null;
            }
            while (!StringsKt.c2(name, this.f115629a.get(size), true)) {
                if (size == iC) {
                    return null;
                }
                size -= 2;
            }
            return this.f115629a.get(size + 1);
        }

        @qd.l
        public final List<String> k() {
            return this.f115629a;
        }

        @qd.l
        public final a l(@qd.l String name) {
            Intrinsics.p(name, "name");
            int i10 = 0;
            while (i10 < this.f115629a.size()) {
                if (StringsKt.c2(name, this.f115629a.get(i10), true)) {
                    this.f115629a.remove(i10);
                    this.f115629a.remove(i10);
                    i10 -= 2;
                }
                i10 += 2;
            }
            return this;
        }

        @qd.l
        public final a m(@qd.l String name, @qd.l String value) {
            Intrinsics.p(name, "name");
            Intrinsics.p(value, "value");
            b bVar = u.f115627b;
            bVar.f(name);
            bVar.g(value, name);
            l(name);
            g(name, value);
            return this;
        }

        @qd.l
        @IgnoreJRERequirement
        public final a n(@qd.l String name, @qd.l Instant value) {
            Intrinsics.p(name, "name");
            Intrinsics.p(value, "value");
            o(name, new Date(value.toEpochMilli()));
            return this;
        }

        @qd.l
        public final a o(@qd.l String name, @qd.l Date value) {
            Intrinsics.p(name, "name");
            Intrinsics.p(value, "value");
            m(name, okhttp3.internal.http.c.b(value));
            return this;
        }
    }

    /* JADX INFO: compiled from: Headers.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0013\u001a\u00020\u00102\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005H\u0007¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u0010*\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0014H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0018\u001a\u00020\u00102\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0014H\u0007¢\u0006\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, d2 = {"Lokhttp3/u$b;", "", "<init>", "()V", "", "", "namesAndValues", "name", "h", "([Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "f", "(Ljava/lang/String;)V", "value", "g", "(Ljava/lang/String;Ljava/lang/String;)V", "Lokhttp3/u;", "j", "([Ljava/lang/String;)Lokhttp3/u;", "b", "", "i", "(Ljava/util/Map;)Lokhttp3/u;", "headers", "a", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHeaders.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Headers.kt\nokhttp3/Headers$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,458:1\n1#2:459\n*E\n"})
    public static final class b {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void f(String str) {
            if (str.length() <= 0) {
                throw new IllegalArgumentException("name is empty");
            }
            int length = str.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = str.charAt(i10);
                if ('!' > cCharAt || cCharAt >= 127) {
                    throw new IllegalArgumentException(gc.f.y("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i10), str).toString());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void g(String str, String str2) {
            int length = str.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = str.charAt(i10);
                if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(gc.f.y("Unexpected char %#04x at %d in %s value", Integer.valueOf(cCharAt), Integer.valueOf(i10), str2));
                    sb2.append(gc.f.O(str2) ? "" : ": ".concat(str));
                    throw new IllegalArgumentException(sb2.toString().toString());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String h(String[] strArr, String str) {
            int length = strArr.length - 2;
            int iC = ProgressionUtilKt.c(length, 0, -2);
            if (iC > length) {
                return null;
            }
            while (!StringsKt.c2(str, strArr[length], true)) {
                if (length == iC) {
                    return null;
                }
                length -= 2;
            }
            return strArr[length + 1];
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "function moved to extension", replaceWith = @ReplaceWith(expression = "headers.toHeaders()", imports = {}))
        @qd.l
        @JvmName(name = "-deprecated_of")
        public final u a(@qd.l Map<String, String> headers) {
            Intrinsics.p(headers, "headers");
            return i(headers);
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "function name changed", replaceWith = @ReplaceWith(expression = "headersOf(*namesAndValues)", imports = {}))
        @qd.l
        @JvmName(name = "-deprecated_of")
        public final u b(@qd.l String... namesAndValues) {
            Intrinsics.p(namesAndValues, "namesAndValues");
            return j((String[]) Arrays.copyOf(namesAndValues, namesAndValues.length));
        }

        @JvmStatic
        @qd.l
        @JvmName(name = "of")
        public final u i(@qd.l Map<String, String> map) {
            Intrinsics.p(map, "<this>");
            String[] strArr = new String[map.size() * 2];
            int i10 = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                String string = StringsKt.b6(key).toString();
                String string2 = StringsKt.b6(value).toString();
                f(string);
                g(string2, string);
                strArr[i10] = string;
                strArr[i10 + 1] = string2;
                i10 += 2;
            }
            return new u(strArr, null);
        }

        @JvmStatic
        @qd.l
        @JvmName(name = "of")
        public final u j(@qd.l String... namesAndValues) {
            Intrinsics.p(namesAndValues, "namesAndValues");
            if (namesAndValues.length % 2 != 0) {
                throw new IllegalArgumentException("Expected alternating header names and values");
            }
            String[] strArr = (String[]) namesAndValues.clone();
            int length = strArr.length;
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                String str = strArr[i11];
                if (str == null) {
                    throw new IllegalArgumentException("Headers cannot be null");
                }
                strArr[i11] = StringsKt.b6(str).toString();
            }
            int iC = ProgressionUtilKt.c(0, strArr.length - 1, 2);
            if (iC >= 0) {
                while (true) {
                    String str2 = strArr[i10];
                    String str3 = strArr[i10 + 1];
                    f(str2);
                    g(str3, str2);
                    if (i10 == iC) {
                        break;
                    }
                    i10 += 2;
                }
            }
            return new u(strArr, null);
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ u(String[] strArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(strArr);
    }

    @JvmStatic
    @qd.l
    @JvmName(name = "of")
    public static final u n(@qd.l Map<String, String> map) {
        return f115627b.i(map);
    }

    @JvmStatic
    @qd.l
    @JvmName(name = "of")
    public static final u o(@qd.l String... strArr) {
        return f115627b.j(strArr);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "size", imports = {}))
    @JvmName(name = "-deprecated_size")
    public final int b() {
        return size();
    }

    public final long c() {
        String[] strArr = this.f115628a;
        long length = strArr.length * 2;
        int length2 = strArr.length;
        for (int i10 = 0; i10 < length2; i10++) {
            length += (long) this.f115628a[i10].length();
        }
        return length;
    }

    @qd.m
    public final String e(@qd.l String name) {
        Intrinsics.p(name, "name");
        return f115627b.h(this.f115628a, name);
    }

    public boolean equals(@qd.m Object obj) {
        return (obj instanceof u) && Arrays.equals(this.f115628a, ((u) obj).f115628a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f115628a);
    }

    @qd.m
    public final Date i(@qd.l String name) {
        Intrinsics.p(name, "name");
        String strE = e(name);
        if (strE != null) {
            return okhttp3.internal.http.c.a(strE);
        }
        return null;
    }

    @Override // java.lang.Iterable
    @qd.l
    public Iterator<Pair<? extends String, ? extends String>> iterator() {
        int size = size();
        Pair[] pairArr = new Pair[size];
        for (int i10 = 0; i10 < size; i10++) {
            pairArr[i10] = new Pair(l(i10), s(i10));
        }
        return ArrayIteratorKt.a(pairArr);
    }

    @qd.m
    @IgnoreJRERequirement
    public final Instant j(@qd.l String name) {
        Intrinsics.p(name, "name");
        Date dateI = i(name);
        if (dateI != null) {
            return dateI.toInstant();
        }
        return null;
    }

    @qd.l
    public final String l(int i10) {
        return this.f115628a[i10 * 2];
    }

    @qd.l
    public final a m() {
        a aVar = new a();
        CollectionsKt.u0(aVar.k(), this.f115628a);
        return aVar;
    }

    @qd.l
    public final Set<String> names() {
        StringsKt.i2(StringCompanionObject.f108349a);
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            treeSet.add(l(i10));
        }
        Set<String> setUnmodifiableSet = Collections.unmodifiableSet(treeSet);
        Intrinsics.o(setUnmodifiableSet, "unmodifiableSet(result)");
        return setUnmodifiableSet;
    }

    @qd.l
    public final Map<String, List<String>> q() {
        StringsKt.i2(StringCompanionObject.f108349a);
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            String strL = l(i10);
            Locale US = Locale.US;
            Intrinsics.o(US, "US");
            String lowerCase = strL.toLowerCase(US);
            Intrinsics.o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            List arrayList = (List) treeMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(lowerCase, arrayList);
            }
            arrayList.add(s(i10));
        }
        return treeMap;
    }

    @qd.l
    public final String s(int i10) {
        return this.f115628a[(i10 * 2) + 1];
    }

    @JvmName(name = "size")
    public final int size() {
        return this.f115628a.length / 2;
    }

    @qd.l
    public final List<String> t(@qd.l String name) {
        Intrinsics.p(name, "name");
        int size = size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            if (StringsKt.c2(name, l(i10), true)) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(s(i10));
            }
        }
        if (arrayList == null) {
            return EmptyList.f107855a;
        }
        List<String> listUnmodifiableList = Collections.unmodifiableList(arrayList);
        Intrinsics.o(listUnmodifiableList, "{\n      Collections.unmodifiableList(result)\n    }");
        return listUnmodifiableList;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            String strL = l(i10);
            String strS = s(i10);
            sb2.append(strL);
            sb2.append(": ");
            if (gc.f.O(strL)) {
                strS = "██";
            }
            sb2.append(strS);
            sb2.append("\n");
        }
        String string = sb2.toString();
        Intrinsics.o(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    private u(String[] strArr) {
        this.f115628a = strArr;
    }
}