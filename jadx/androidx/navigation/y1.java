package androidx.navigation;

import android.net.Uri;
import androidx.annotation.c1;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;

/* JADX INFO: compiled from: NavDeepLinkRequest.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0016\u0018\u00002\u00020\u0001:\u0001\fB-\b\u0007\u0012\u000e\u0010\u0004\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0004\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u0012"}, d2 = {"Landroidx/navigation/y1;", "", "Landroid/net/Uri;", "Landroidx/navigation/NavUri;", "uri", "", "action", "mimeType", "<init>", "(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "a", "Landroid/net/Uri;", "c", "()Landroid/net/Uri;", "b", "Ljava/lang/String;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final Uri f59411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final String f59412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final String f59413c;

    /* JADX INFO: compiled from: NavDeepLinkRequest.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00002\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\fJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\r\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014¨\u0006\u0017"}, d2 = {"Landroidx/navigation/y1$a;", "", "<init>", "()V", "Landroid/net/Uri;", "Landroidx/navigation/NavUri;", "uri", "g", "(Landroid/net/Uri;)Landroidx/navigation/y1$a;", "", "action", "e", "(Ljava/lang/String;)Landroidx/navigation/y1$a;", "mimeType", "f", "Landroidx/navigation/y1;", "a", "()Landroidx/navigation/y1;", "Landroid/net/Uri;", "b", "Ljava/lang/String;", "c", "d", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavDeepLinkRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavDeepLinkRequest.kt\nandroidx/navigation/NavDeepLinkRequest$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,172:1\n1#2:173\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final C0490a f59414d = new C0490a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.m
        private Uri f59415a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private String f59416b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        private String f59417c;

        /* JADX INFO: renamed from: androidx.navigation.y1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NavDeepLinkRequest.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Landroidx/navigation/y1$a$a;", "", "<init>", "()V", "Landroid/net/Uri;", "Landroidx/navigation/NavUri;", "uri", "Landroidx/navigation/y1$a;", "c", "(Landroid/net/Uri;)Landroidx/navigation/y1$a;", "", "action", "a", "(Ljava/lang/String;)Landroidx/navigation/y1$a;", "mimeType", "b", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class C0490a {
            private C0490a() {
            }

            @JvmStatic
            @qd.l
            public final a a(@qd.l String action) {
                Intrinsics.p(action, "action");
                if (action.length() <= 0) {
                    throw new IllegalArgumentException("The NavDeepLinkRequest cannot have an empty action.");
                }
                a aVar = new a();
                aVar.e(action);
                return aVar;
            }

            @JvmStatic
            @qd.l
            public final a b(@qd.l String mimeType) {
                Intrinsics.p(mimeType, "mimeType");
                a aVar = new a();
                aVar.f(mimeType);
                return aVar;
            }

            @JvmStatic
            @qd.l
            public final a c(@qd.l Uri uri) {
                Intrinsics.p(uri, "uri");
                a aVar = new a();
                aVar.g(uri);
                return aVar;
            }

            public C0490a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        private a() {
        }

        @JvmStatic
        @qd.l
        public static final a b(@qd.l String str) {
            return f59414d.a(str);
        }

        @JvmStatic
        @qd.l
        public static final a c(@qd.l String str) {
            return f59414d.b(str);
        }

        @JvmStatic
        @qd.l
        public static final a d(@qd.l Uri uri) {
            return f59414d.c(uri);
        }

        @qd.l
        public final y1 a() {
            return new y1(this.f59415a, this.f59416b, this.f59417c);
        }

        @qd.l
        public final a e(@qd.l String action) {
            Intrinsics.p(action, "action");
            if (action.length() <= 0) {
                throw new IllegalArgumentException("The NavDeepLinkRequest cannot have an empty action.");
            }
            this.f59416b = action;
            return this;
        }

        @qd.l
        public final a f(@qd.l String mimeType) {
            Intrinsics.p(mimeType, "mimeType");
            if (!new Regex("^[-\\w*.]+/[-\\w+*.]+$").m(mimeType)) {
                throw new IllegalArgumentException(android.support.v4.media.d.a("The given mimeType ", mimeType, " does not match to required \"type/subtype\" format").toString());
            }
            this.f59417c = mimeType;
            return this;
        }

        @qd.l
        public final a g(@qd.l Uri uri) {
            Intrinsics.p(uri, "uri");
            this.f59415a = uri;
            return this;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public y1(@qd.m Uri uri, @qd.m String str, @qd.m String str2) {
        this.f59411a = uri;
        this.f59412b = str;
        this.f59413c = str2;
    }

    @qd.m
    public String a() {
        return this.f59412b;
    }

    @qd.m
    public String b() {
        return this.f59413c;
    }

    @qd.m
    public Uri c() {
        return this.f59411a;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("NavDeepLinkRequest{");
        if (c() != null) {
            sb2.append(" uri=");
            sb2.append(String.valueOf(c()));
        }
        if (a() != null) {
            sb2.append(" action=");
            sb2.append(a());
        }
        if (b() != null) {
            sb2.append(" mimetype=");
            sb2.append(b());
        }
        sb2.append(" }");
        String string = sb2.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }
}