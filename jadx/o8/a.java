package o8;

import android.support.v4.media.d;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: GetChatInsightConfigState.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lo8/a;", "", "<init>", "()V", "a", "b", "c", "Lo8/a$a;", "Lo8/a$b;", "Lo8/a$c;", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 1)
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f114533a = 0;

    /* JADX INFO: renamed from: o8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GetChatInsightConfigState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0015"}, d2 = {"Lo8/a$a;", "Lo8/a;", "", "url", "<init>", "(Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)Lo8/a$a;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @y0(parameters = 1)
    public static final class C1248a extends a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f114534c = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @l
        private final String f114535b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1248a(@l String url) {
            super(null);
            Intrinsics.p(url, "url");
            this.f114535b = url;
        }

        public static /* synthetic */ C1248a c(C1248a c1248a, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = c1248a.f114535b;
            }
            return c1248a.b(str);
        }

        @l
        public final String a() {
            return this.f114535b;
        }

        @l
        public final C1248a b(@l String url) {
            Intrinsics.p(url, "url");
            return new C1248a(url);
        }

        @l
        public final String d() {
            return this.f114535b;
        }

        public boolean equals(@m Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C1248a) && Intrinsics.g(this.f114535b, ((C1248a) obj).f114535b);
        }

        public int hashCode() {
            return this.f114535b.hashCode();
        }

        @l
        public String toString() {
            return d.a("OnShowChatInsightGuideBubble(url=", this.f114535b, ")");
        }
    }

    /* JADX INFO: compiled from: GetChatInsightConfigState.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lo8/a$b;", "Lo8/a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @y0(parameters = 1)
    public static final class b extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @l
        public static final b f114536b = new b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f114537c = 0;

        private b() {
            super(null);
        }

        public boolean equals(@m Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return 1089441647;
        }

        @l
        public String toString() {
            return "OnShowNativeFeedbackPage";
        }
    }

    /* JADX INFO: compiled from: GetChatInsightConfigState.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lo8/a$c;", "Lo8/a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @y0(parameters = 1)
    public static final class c extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @l
        public static final c f114538b = new c();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f114539c = 0;

        private c() {
            super(null);
        }

        public boolean equals(@m Object obj) {
            return this == obj || (obj instanceof c);
        }

        public int hashCode() {
            return 204842057;
        }

        @l
        public String toString() {
            return "OnShowNothing";
        }
    }

    public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private a() {
    }
}