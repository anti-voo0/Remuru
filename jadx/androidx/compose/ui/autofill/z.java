package androidx.compose.ui.autofill;

import kotlin.Metadata;

/* JADX INFO: compiled from: ContentType.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003J\u0018\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H¦\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0001\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/autofill/z;", "", "other", "a", "(Landroidx/compose/ui/autofill/z;)Landroidx/compose/ui/autofill/z;", "Landroidx/compose/ui/autofill/h;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f31759a = a.f31760a;

    /* JADX INFO: compiled from: ContentType.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bL\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u001e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001d\u0010\bR\u0017\u0010!\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b \u0010\bR\u0017\u0010#\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u0006\u001a\u0004\b\u001f\u0010\bR\u0017\u0010%\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\u0006\u001a\u0004\b$\u0010\bR\u0017\u0010'\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\u0006\u001a\u0004\b&\u0010\bR\u0017\u0010(\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\"\u0010\bR\u0017\u0010)\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u0017\u0010*\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\r\u0010\bR\u0017\u0010,\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010-\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010/\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b.\u0010\bR\u0017\u00101\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b0\u0010\bR\u0017\u00104\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b2\u0010\u0006\u001a\u0004\b3\u0010\bR\u0017\u00105\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b3\u0010\u0006\u001a\u0004\b2\u0010\bR\u0017\u00107\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b6\u0010\u0006\u001a\u0004\b6\u0010\bR\u0017\u0010:\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b8\u0010\u0006\u001a\u0004\b9\u0010\bR\u0017\u0010;\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b9\u0010\u0006\u001a\u0004\b8\u0010\bR\u0017\u0010=\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b<\u0010\u0006\u001a\u0004\b<\u0010\bR\u0017\u0010?\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b>\u0010\u0006\u001a\u0004\b>\u0010\bR\u0017\u0010B\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b@\u0010\u0006\u001a\u0004\bA\u0010\bR\u0017\u0010D\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bA\u0010\u0006\u001a\u0004\bC\u0010\bR\u0017\u0010E\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bC\u0010\u0006\u001a\u0004\b@\u0010\bR\u0017\u0010G\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bF\u0010\u0006\u001a\u0004\bF\u0010\bR\u0017\u0010H\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b+\u0010\bR\u0017\u0010I\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u0017\u0010J\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b0\u0010\u0006\u001a\u0004\b\u0013\u0010\bR\u0017\u0010L\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bK\u0010\u0006\u001a\u0004\b\u0019\u0010\bR\u0017\u0010M\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u0017\u0010O\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bN\u0010\u0006\u001a\u0004\bK\u0010\b¨\u0006P"}, d2 = {"Landroidx/compose/ui/autofill/z$a;", "", "<init>", "()V", "Landroidx/compose/ui/autofill/z;", "b", "Landroidx/compose/ui/autofill/z;", "J", "()Landroidx/compose/ui/autofill/z;", "Username", "c", "t", "Password", "d", "p", "EmailAddress", "e", "s", "NewUsername", "f", "r", "NewPassword", "g", "F", "PostalAddress", "h", "G", "PostalCode", "i", "n", "CreditCardNumber", "j", "o", "CreditCardSecurityCode", "k", "CreditCardExpirationDate", "l", "CreditCardExpirationMonth", "m", "CreditCardExpirationYear", "CreditCardExpirationDay", "AddressCountry", "AddressRegion", "q", "AddressLocality", "AddressStreet", "a", "AddressAuxiliaryDetails", "H", "PostalCodeExtended", "u", "v", "PersonFullName", "PersonFirstName", "w", "PersonLastName", "x", "y", "PersonMiddleName", "PersonMiddleInitial", "z", "PersonNamePrefix", "A", "PersonNameSuffix", "B", "C", "PhoneNumber", "D", "PhoneNumberDevice", "PhoneCountryCode", "E", "PhoneNumberNational", "Gender", "BirthDateFull", "BirthDateDay", "I", "BirthDateMonth", "BirthDateYear", "K", "SmsOtpCode", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f31760a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private static final z f31761b = a0.a("username");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private static final z f31762c = a0.a("password");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private static final z f31763d = a0.a("emailAddress");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private static final z f31764e = a0.a("newUsername");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        private static final z f31765f = a0.a("newPassword");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        private static final z f31766g = a0.a("postalAddress");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.l
        private static final z f31767h = a0.a("postalCode");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.l
        private static final z f31768i = a0.a("creditCardNumber");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @qd.l
        private static final z f31769j = a0.a("creditCardSecurityCode");

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @qd.l
        private static final z f31770k = a0.a("creditCardExpirationDate");

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @qd.l
        private static final z f31771l = a0.a("creditCardExpirationMonth");

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @qd.l
        private static final z f31772m = a0.a("creditCardExpirationYear");

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @qd.l
        private static final z f31773n = a0.a("creditCardExpirationDay");

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        @qd.l
        private static final z f31774o = a0.a("addressCountry");

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        @qd.l
        private static final z f31775p = a0.a("addressRegion");

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        @qd.l
        private static final z f31776q = a0.a("addressLocality");

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        @qd.l
        private static final z f31777r = a0.a("streetAddress");

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        @qd.l
        private static final z f31778s = a0.a("extendedAddress");

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        @qd.l
        private static final z f31779t = a0.a("extendedPostalCode");

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        @qd.l
        private static final z f31780u = a0.a("personName");

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        @qd.l
        private static final z f31781v = a0.a("personGivenName");

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        @qd.l
        private static final z f31782w = a0.a("personFamilyName");

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        @qd.l
        private static final z f31783x = a0.a("personMiddleName");

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        @qd.l
        private static final z f31784y = a0.a("personMiddleInitial");

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        @qd.l
        private static final z f31785z = a0.a("personNamePrefix");

        @qd.l
        private static final z A = a0.a("personNameSuffix");

        @qd.l
        private static final z B = a0.a("phoneNumber");

        @qd.l
        private static final z C = a0.a("phoneNumberDevice");

        @qd.l
        private static final z D = a0.a("phoneCountryCode");

        @qd.l
        private static final z E = a0.a("phoneNational");

        @qd.l
        private static final z F = a0.a("gender");

        @qd.l
        private static final z G = a0.a("birthDateFull");

        @qd.l
        private static final z H = a0.a("birthDateDay");

        @qd.l
        private static final z I = a0.a("birthDateMonth");

        @qd.l
        private static final z J = a0.a("birthDateYear");

        @qd.l
        private static final z K = a0.a("smsOTPCode");

        private a() {
        }

        @qd.l
        public final z A() {
            return A;
        }

        @qd.l
        public final z B() {
            return D;
        }

        @qd.l
        public final z C() {
            return B;
        }

        @qd.l
        public final z D() {
            return C;
        }

        @qd.l
        public final z E() {
            return E;
        }

        @qd.l
        public final z F() {
            return f31766g;
        }

        @qd.l
        public final z G() {
            return f31767h;
        }

        @qd.l
        public final z H() {
            return f31779t;
        }

        @qd.l
        public final z I() {
            return K;
        }

        @qd.l
        public final z J() {
            return f31761b;
        }

        @qd.l
        public final z a() {
            return f31778s;
        }

        @qd.l
        public final z b() {
            return f31774o;
        }

        @qd.l
        public final z c() {
            return f31776q;
        }

        @qd.l
        public final z d() {
            return f31775p;
        }

        @qd.l
        public final z e() {
            return f31777r;
        }

        @qd.l
        public final z f() {
            return H;
        }

        @qd.l
        public final z g() {
            return G;
        }

        @qd.l
        public final z h() {
            return I;
        }

        @qd.l
        public final z i() {
            return J;
        }

        @qd.l
        public final z j() {
            return f31770k;
        }

        @qd.l
        public final z k() {
            return f31773n;
        }

        @qd.l
        public final z l() {
            return f31771l;
        }

        @qd.l
        public final z m() {
            return f31772m;
        }

        @qd.l
        public final z n() {
            return f31768i;
        }

        @qd.l
        public final z o() {
            return f31769j;
        }

        @qd.l
        public final z p() {
            return f31763d;
        }

        @qd.l
        public final z q() {
            return F;
        }

        @qd.l
        public final z r() {
            return f31765f;
        }

        @qd.l
        public final z s() {
            return f31764e;
        }

        @qd.l
        public final z t() {
            return f31762c;
        }

        @qd.l
        public final z u() {
            return f31781v;
        }

        @qd.l
        public final z v() {
            return f31780u;
        }

        @qd.l
        public final z w() {
            return f31782w;
        }

        @qd.l
        public final z x() {
            return f31784y;
        }

        @qd.l
        public final z y() {
            return f31783x;
        }

        @qd.l
        public final z z() {
            return f31785z;
        }
    }

    @qd.l
    z a(@qd.l z zVar);
}