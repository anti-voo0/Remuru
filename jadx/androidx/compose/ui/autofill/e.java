package androidx.compose.ui.autofill;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidAutofillType.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\"6\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000j\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002`\u00038\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u0012\u0004\b\u0004\u0010\u0006\"\u001e\u0010\f\u001a\u00020\u0002*\u00020\u00018@X\u0080\u0004¢\u0006\f\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Ljava/util/HashMap;", "Landroidx/compose/ui/autofill/v;", "", "Lkotlin/collections/HashMap;", "a", "Ljava/util/HashMap;", "()V", "androidAutofillTypes", "b", "(Landroidx/compose/ui/autofill/v;)Ljava/lang/String;", "c", "(Landroidx/compose/ui/autofill/v;)V", "androidType", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidAutofillType.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidAutofillType.android.kt\nandroidx/compose/ui/autofill/AndroidAutofillType_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,109:1\n1#2:110\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final HashMap<v, String> f31723a = MapsKt.M(new Pair(v.EmailAddress, "emailAddress"), new Pair(v.Username, "username"), new Pair(v.Password, "password"), new Pair(v.NewUsername, "newUsername"), new Pair(v.NewPassword, "newPassword"), new Pair(v.PostalAddress, "postalAddress"), new Pair(v.PostalCode, "postalCode"), new Pair(v.CreditCardNumber, "creditCardNumber"), new Pair(v.CreditCardSecurityCode, "creditCardSecurityCode"), new Pair(v.CreditCardExpirationDate, "creditCardExpirationDate"), new Pair(v.CreditCardExpirationMonth, "creditCardExpirationMonth"), new Pair(v.CreditCardExpirationYear, "creditCardExpirationYear"), new Pair(v.CreditCardExpirationDay, "creditCardExpirationDay"), new Pair(v.AddressCountry, "addressCountry"), new Pair(v.AddressRegion, "addressRegion"), new Pair(v.AddressLocality, "addressLocality"), new Pair(v.AddressStreet, "streetAddress"), new Pair(v.AddressAuxiliaryDetails, "extendedAddress"), new Pair(v.PostalCodeExtended, "extendedPostalCode"), new Pair(v.PersonFullName, "personName"), new Pair(v.PersonFirstName, "personGivenName"), new Pair(v.PersonLastName, "personFamilyName"), new Pair(v.PersonMiddleName, "personMiddleName"), new Pair(v.PersonMiddleInitial, "personMiddleInitial"), new Pair(v.PersonNamePrefix, "personNamePrefix"), new Pair(v.PersonNameSuffix, "personNameSuffix"), new Pair(v.PhoneNumber, "phoneNumber"), new Pair(v.PhoneNumberDevice, "phoneNumberDevice"), new Pair(v.PhoneCountryCode, "phoneCountryCode"), new Pair(v.PhoneNumberNational, "phoneNational"), new Pair(v.Gender, "gender"), new Pair(v.BirthDateFull, "birthDateFull"), new Pair(v.BirthDateDay, "birthDateDay"), new Pair(v.BirthDateMonth, "birthDateMonth"), new Pair(v.BirthDateYear, "birthDateYear"), new Pair(v.SmsOtpCode, "smsOTPCode"));

    private static /* synthetic */ void a() {
    }

    @qd.l
    public static final String b(@qd.l v vVar) {
        String str = f31723a.get(vVar);
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("Unsupported autofill type");
    }

    public static /* synthetic */ void c(v vVar) {
    }
}