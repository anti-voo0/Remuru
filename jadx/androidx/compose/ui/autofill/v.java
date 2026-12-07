package androidx.compose.ui.autofill;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AutofillType.kt */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "Use the new semantics-based API and androidx.compose.ui.autofill.ContentType instead.")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b'\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'¨\u0006("}, d2 = {"Landroidx/compose/ui/autofill/v;", "", "<init>", "(Ljava/lang/String;I)V", "EmailAddress", "Username", "Password", "NewUsername", "NewPassword", "PostalAddress", "PostalCode", "CreditCardNumber", "CreditCardSecurityCode", "CreditCardExpirationDate", "CreditCardExpirationMonth", "CreditCardExpirationYear", "CreditCardExpirationDay", "AddressCountry", "AddressRegion", "AddressLocality", "AddressStreet", "AddressAuxiliaryDetails", "PostalCodeExtended", "PersonFullName", "PersonFirstName", "PersonLastName", "PersonMiddleName", "PersonMiddleInitial", "PersonNamePrefix", "PersonNameSuffix", "PhoneNumber", "PhoneNumberDevice", "PhoneCountryCode", "PhoneNumberNational", "Gender", "BirthDateFull", "BirthDateDay", "BirthDateMonth", "BirthDateYear", "SmsOtpCode", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class v {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ v[] $VALUES;
    public static final v EmailAddress = new v("EmailAddress", 0);
    public static final v Username = new v("Username", 1);
    public static final v Password = new v("Password", 2);
    public static final v NewUsername = new v("NewUsername", 3);
    public static final v NewPassword = new v("NewPassword", 4);
    public static final v PostalAddress = new v("PostalAddress", 5);
    public static final v PostalCode = new v("PostalCode", 6);
    public static final v CreditCardNumber = new v("CreditCardNumber", 7);
    public static final v CreditCardSecurityCode = new v("CreditCardSecurityCode", 8);
    public static final v CreditCardExpirationDate = new v("CreditCardExpirationDate", 9);
    public static final v CreditCardExpirationMonth = new v("CreditCardExpirationMonth", 10);
    public static final v CreditCardExpirationYear = new v("CreditCardExpirationYear", 11);
    public static final v CreditCardExpirationDay = new v("CreditCardExpirationDay", 12);
    public static final v AddressCountry = new v("AddressCountry", 13);
    public static final v AddressRegion = new v("AddressRegion", 14);
    public static final v AddressLocality = new v("AddressLocality", 15);
    public static final v AddressStreet = new v("AddressStreet", 16);
    public static final v AddressAuxiliaryDetails = new v("AddressAuxiliaryDetails", 17);
    public static final v PostalCodeExtended = new v("PostalCodeExtended", 18);
    public static final v PersonFullName = new v("PersonFullName", 19);
    public static final v PersonFirstName = new v("PersonFirstName", 20);
    public static final v PersonLastName = new v("PersonLastName", 21);
    public static final v PersonMiddleName = new v("PersonMiddleName", 22);
    public static final v PersonMiddleInitial = new v("PersonMiddleInitial", 23);
    public static final v PersonNamePrefix = new v("PersonNamePrefix", 24);
    public static final v PersonNameSuffix = new v("PersonNameSuffix", 25);
    public static final v PhoneNumber = new v("PhoneNumber", 26);
    public static final v PhoneNumberDevice = new v("PhoneNumberDevice", 27);
    public static final v PhoneCountryCode = new v("PhoneCountryCode", 28);
    public static final v PhoneNumberNational = new v("PhoneNumberNational", 29);
    public static final v Gender = new v("Gender", 30);
    public static final v BirthDateFull = new v("BirthDateFull", 31);
    public static final v BirthDateDay = new v("BirthDateDay", 32);
    public static final v BirthDateMonth = new v("BirthDateMonth", 33);
    public static final v BirthDateYear = new v("BirthDateYear", 34);
    public static final v SmsOtpCode = new v("SmsOtpCode", 35);

    static {
        v[] vVarArrA = a();
        $VALUES = vVarArrA;
        $ENTRIES = EnumEntriesKt.c(vVarArrA);
    }

    private v(String str, int i10) {
    }

    private static final /* synthetic */ v[] a() {
        return new v[]{EmailAddress, Username, Password, NewUsername, NewPassword, PostalAddress, PostalCode, CreditCardNumber, CreditCardSecurityCode, CreditCardExpirationDate, CreditCardExpirationMonth, CreditCardExpirationYear, CreditCardExpirationDay, AddressCountry, AddressRegion, AddressLocality, AddressStreet, AddressAuxiliaryDetails, PostalCodeExtended, PersonFullName, PersonFirstName, PersonLastName, PersonMiddleName, PersonMiddleInitial, PersonNamePrefix, PersonNameSuffix, PhoneNumber, PhoneNumberDevice, PhoneCountryCode, PhoneNumberNational, Gender, BirthDateFull, BirthDateDay, BirthDateMonth, BirthDateYear, SmsOtpCode};
    }

    @qd.l
    public static EnumEntries<v> b() {
        return $ENTRIES;
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) $VALUES.clone();
    }
}