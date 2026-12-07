.class public final Landroidx/compose/ui/autofill/e;
.super Ljava/lang/Object;
.source "AndroidAutofillType.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidAutofillType.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidAutofillType.android.kt\nandroidx/compose/ui/autofill/AndroidAutofillType_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,109:1\n1#2:110\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\n\"6\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000j\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002`\u00038\u0002X\u0082\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u0005\u0012\u0004\u0008\u0004\u0010\u0006\"\u001e\u0010\u000c\u001a\u00020\u0002*\u00020\u00018@X\u0080\u0004\u00a2\u0006\u000c\u0012\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u0008\u0010\t\u00a8\u0006\r"
    }
    d2 = {
        "Ljava/util/HashMap;",
        "Landroidx/compose/ui/autofill/v;",
        "",
        "Lkotlin/collections/HashMap;",
        "a",
        "Ljava/util/HashMap;",
        "()V",
        "androidAutofillTypes",
        "b",
        "(Landroidx/compose/ui/autofill/v;)Ljava/lang/String;",
        "c",
        "(Landroidx/compose/ui/autofill/v;)V",
        "androidType",
        "ui"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAndroidAutofillType.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidAutofillType.android.kt\nandroidx/compose/ui/autofill/AndroidAutofillType_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,109:1\n1#2:110\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Landroidx/compose/ui/autofill/v;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 38

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/autofill/v;->EmailAddress:Landroidx/compose/ui/autofill/v;

    .line 3
    new-instance v1, Lkotlin/Pair;

    .line 5
    const-string v2, "emailAddress"

    .line 7
    invoke-direct {v1, v0, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 10
    sget-object v0, Landroidx/compose/ui/autofill/v;->Username:Landroidx/compose/ui/autofill/v;

    .line 12
    new-instance v2, Lkotlin/Pair;

    .line 14
    const-string v3, "username"

    .line 16
    invoke-direct {v2, v0, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 19
    sget-object v0, Landroidx/compose/ui/autofill/v;->Password:Landroidx/compose/ui/autofill/v;

    .line 21
    new-instance v3, Lkotlin/Pair;

    .line 23
    const-string v4, "password"

    .line 25
    invoke-direct {v3, v0, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 28
    sget-object v0, Landroidx/compose/ui/autofill/v;->NewUsername:Landroidx/compose/ui/autofill/v;

    .line 30
    new-instance v4, Lkotlin/Pair;

    .line 32
    const-string v5, "newUsername"

    .line 34
    invoke-direct {v4, v0, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 37
    sget-object v0, Landroidx/compose/ui/autofill/v;->NewPassword:Landroidx/compose/ui/autofill/v;

    .line 39
    new-instance v5, Lkotlin/Pair;

    .line 41
    const-string v6, "newPassword"

    .line 43
    invoke-direct {v5, v0, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 46
    sget-object v0, Landroidx/compose/ui/autofill/v;->PostalAddress:Landroidx/compose/ui/autofill/v;

    .line 48
    new-instance v6, Lkotlin/Pair;

    .line 50
    const-string v7, "postalAddress"

    .line 52
    invoke-direct {v6, v0, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 55
    sget-object v0, Landroidx/compose/ui/autofill/v;->PostalCode:Landroidx/compose/ui/autofill/v;

    .line 57
    new-instance v7, Lkotlin/Pair;

    .line 59
    const-string v8, "postalCode"

    .line 61
    invoke-direct {v7, v0, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 64
    sget-object v0, Landroidx/compose/ui/autofill/v;->CreditCardNumber:Landroidx/compose/ui/autofill/v;

    .line 66
    new-instance v8, Lkotlin/Pair;

    .line 68
    const-string v9, "creditCardNumber"

    .line 70
    invoke-direct {v8, v0, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 73
    sget-object v0, Landroidx/compose/ui/autofill/v;->CreditCardSecurityCode:Landroidx/compose/ui/autofill/v;

    .line 75
    new-instance v9, Lkotlin/Pair;

    .line 77
    const-string v10, "creditCardSecurityCode"

    .line 79
    invoke-direct {v9, v0, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 82
    sget-object v0, Landroidx/compose/ui/autofill/v;->CreditCardExpirationDate:Landroidx/compose/ui/autofill/v;

    .line 84
    new-instance v10, Lkotlin/Pair;

    .line 86
    const-string v11, "creditCardExpirationDate"

    .line 88
    invoke-direct {v10, v0, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 91
    sget-object v0, Landroidx/compose/ui/autofill/v;->CreditCardExpirationMonth:Landroidx/compose/ui/autofill/v;

    .line 93
    new-instance v11, Lkotlin/Pair;

    .line 95
    const-string v12, "creditCardExpirationMonth"

    .line 97
    invoke-direct {v11, v0, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 100
    sget-object v0, Landroidx/compose/ui/autofill/v;->CreditCardExpirationYear:Landroidx/compose/ui/autofill/v;

    .line 102
    new-instance v12, Lkotlin/Pair;

    .line 104
    const-string v13, "creditCardExpirationYear"

    .line 106
    invoke-direct {v12, v0, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 109
    sget-object v0, Landroidx/compose/ui/autofill/v;->CreditCardExpirationDay:Landroidx/compose/ui/autofill/v;

    .line 111
    new-instance v13, Lkotlin/Pair;

    .line 113
    const-string v14, "creditCardExpirationDay"

    .line 115
    invoke-direct {v13, v0, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 118
    sget-object v0, Landroidx/compose/ui/autofill/v;->AddressCountry:Landroidx/compose/ui/autofill/v;

    .line 120
    new-instance v14, Lkotlin/Pair;

    .line 122
    const-string v15, "addressCountry"

    .line 124
    invoke-direct {v14, v0, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 127
    sget-object v0, Landroidx/compose/ui/autofill/v;->AddressRegion:Landroidx/compose/ui/autofill/v;

    .line 129
    new-instance v15, Lkotlin/Pair;

    .line 131
    move-object/from16 v16, v1

    .line 133
    const-string v1, "addressRegion"

    .line 135
    invoke-direct {v15, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 138
    sget-object v0, Landroidx/compose/ui/autofill/v;->AddressLocality:Landroidx/compose/ui/autofill/v;

    .line 140
    new-instance v1, Lkotlin/Pair;

    .line 142
    move-object/from16 v17, v2

    .line 144
    const-string v2, "addressLocality"

    .line 146
    invoke-direct {v1, v0, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 149
    sget-object v0, Landroidx/compose/ui/autofill/v;->AddressStreet:Landroidx/compose/ui/autofill/v;

    .line 151
    new-instance v2, Lkotlin/Pair;

    .line 153
    move-object/from16 v18, v1

    .line 155
    const-string v1, "streetAddress"

    .line 157
    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 160
    sget-object v0, Landroidx/compose/ui/autofill/v;->AddressAuxiliaryDetails:Landroidx/compose/ui/autofill/v;

    .line 162
    new-instance v1, Lkotlin/Pair;

    .line 164
    move-object/from16 v19, v2

    .line 166
    const-string v2, "extendedAddress"

    .line 168
    invoke-direct {v1, v0, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 171
    sget-object v0, Landroidx/compose/ui/autofill/v;->PostalCodeExtended:Landroidx/compose/ui/autofill/v;

    .line 173
    new-instance v2, Lkotlin/Pair;

    .line 175
    move-object/from16 v20, v1

    .line 177
    const-string v1, "extendedPostalCode"

    .line 179
    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 182
    sget-object v0, Landroidx/compose/ui/autofill/v;->PersonFullName:Landroidx/compose/ui/autofill/v;

    .line 184
    new-instance v1, Lkotlin/Pair;

    .line 186
    move-object/from16 v21, v2

    .line 188
    const-string v2, "personName"

    .line 190
    invoke-direct {v1, v0, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 193
    sget-object v0, Landroidx/compose/ui/autofill/v;->PersonFirstName:Landroidx/compose/ui/autofill/v;

    .line 195
    new-instance v2, Lkotlin/Pair;

    .line 197
    move-object/from16 v22, v1

    .line 199
    const-string v1, "personGivenName"

    .line 201
    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 204
    sget-object v0, Landroidx/compose/ui/autofill/v;->PersonLastName:Landroidx/compose/ui/autofill/v;

    .line 206
    new-instance v1, Lkotlin/Pair;

    .line 208
    move-object/from16 v23, v2

    .line 210
    const-string v2, "personFamilyName"

    .line 212
    invoke-direct {v1, v0, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 215
    sget-object v0, Landroidx/compose/ui/autofill/v;->PersonMiddleName:Landroidx/compose/ui/autofill/v;

    .line 217
    new-instance v2, Lkotlin/Pair;

    .line 219
    move-object/from16 v24, v1

    .line 221
    const-string v1, "personMiddleName"

    .line 223
    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 226
    sget-object v0, Landroidx/compose/ui/autofill/v;->PersonMiddleInitial:Landroidx/compose/ui/autofill/v;

    .line 228
    new-instance v1, Lkotlin/Pair;

    .line 230
    move-object/from16 v25, v2

    .line 232
    const-string v2, "personMiddleInitial"

    .line 234
    invoke-direct {v1, v0, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 237
    sget-object v0, Landroidx/compose/ui/autofill/v;->PersonNamePrefix:Landroidx/compose/ui/autofill/v;

    .line 239
    new-instance v2, Lkotlin/Pair;

    .line 241
    move-object/from16 v26, v1

    .line 243
    const-string v1, "personNamePrefix"

    .line 245
    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 248
    sget-object v0, Landroidx/compose/ui/autofill/v;->PersonNameSuffix:Landroidx/compose/ui/autofill/v;

    .line 250
    new-instance v1, Lkotlin/Pair;

    .line 252
    move-object/from16 v27, v2

    .line 254
    const-string v2, "personNameSuffix"

    .line 256
    invoke-direct {v1, v0, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 259
    sget-object v0, Landroidx/compose/ui/autofill/v;->PhoneNumber:Landroidx/compose/ui/autofill/v;

    .line 261
    new-instance v2, Lkotlin/Pair;

    .line 263
    move-object/from16 v28, v1

    .line 265
    const-string v1, "phoneNumber"

    .line 267
    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 270
    sget-object v0, Landroidx/compose/ui/autofill/v;->PhoneNumberDevice:Landroidx/compose/ui/autofill/v;

    .line 272
    new-instance v1, Lkotlin/Pair;

    .line 274
    move-object/from16 v29, v2

    .line 276
    const-string v2, "phoneNumberDevice"

    .line 278
    invoke-direct {v1, v0, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 281
    sget-object v0, Landroidx/compose/ui/autofill/v;->PhoneCountryCode:Landroidx/compose/ui/autofill/v;

    .line 283
    new-instance v2, Lkotlin/Pair;

    .line 285
    move-object/from16 v30, v1

    .line 287
    const-string v1, "phoneCountryCode"

    .line 289
    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 292
    sget-object v0, Landroidx/compose/ui/autofill/v;->PhoneNumberNational:Landroidx/compose/ui/autofill/v;

    .line 294
    new-instance v1, Lkotlin/Pair;

    .line 296
    move-object/from16 v31, v2

    .line 298
    const-string v2, "phoneNational"

    .line 300
    invoke-direct {v1, v0, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 303
    sget-object v0, Landroidx/compose/ui/autofill/v;->Gender:Landroidx/compose/ui/autofill/v;

    .line 305
    new-instance v2, Lkotlin/Pair;

    .line 307
    move-object/from16 v32, v1

    .line 309
    const-string v1, "gender"

    .line 311
    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 314
    sget-object v0, Landroidx/compose/ui/autofill/v;->BirthDateFull:Landroidx/compose/ui/autofill/v;

    .line 316
    new-instance v1, Lkotlin/Pair;

    .line 318
    move-object/from16 v33, v2

    .line 320
    const-string v2, "birthDateFull"

    .line 322
    invoke-direct {v1, v0, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 325
    sget-object v0, Landroidx/compose/ui/autofill/v;->BirthDateDay:Landroidx/compose/ui/autofill/v;

    .line 327
    new-instance v2, Lkotlin/Pair;

    .line 329
    move-object/from16 v34, v1

    .line 331
    const-string v1, "birthDateDay"

    .line 333
    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 336
    sget-object v0, Landroidx/compose/ui/autofill/v;->BirthDateMonth:Landroidx/compose/ui/autofill/v;

    .line 338
    new-instance v1, Lkotlin/Pair;

    .line 340
    move-object/from16 v35, v2

    .line 342
    const-string v2, "birthDateMonth"

    .line 344
    invoke-direct {v1, v0, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 347
    sget-object v0, Landroidx/compose/ui/autofill/v;->BirthDateYear:Landroidx/compose/ui/autofill/v;

    .line 349
    new-instance v2, Lkotlin/Pair;

    .line 351
    move-object/from16 v36, v1

    .line 353
    const-string v1, "birthDateYear"

    .line 355
    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 358
    sget-object v0, Landroidx/compose/ui/autofill/v;->SmsOtpCode:Landroidx/compose/ui/autofill/v;

    .line 360
    new-instance v1, Lkotlin/Pair;

    .line 362
    move-object/from16 v37, v2

    .line 364
    const-string v2, "smsOTPCode"

    .line 366
    invoke-direct {v1, v0, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 369
    move-object/from16 v2, v36

    .line 371
    move-object/from16 v36, v1

    .line 373
    move-object/from16 v1, v16

    .line 375
    move-object/from16 v16, v18

    .line 377
    move-object/from16 v18, v20

    .line 379
    move-object/from16 v20, v22

    .line 381
    move-object/from16 v22, v24

    .line 383
    move-object/from16 v24, v26

    .line 385
    move-object/from16 v26, v28

    .line 387
    move-object/from16 v28, v30

    .line 389
    move-object/from16 v30, v32

    .line 391
    move-object/from16 v32, v34

    .line 393
    move-object/from16 v34, v2

    .line 395
    move-object/from16 v2, v17

    .line 397
    move-object/from16 v17, v19

    .line 399
    move-object/from16 v19, v21

    .line 401
    move-object/from16 v21, v23

    .line 403
    move-object/from16 v23, v25

    .line 405
    move-object/from16 v25, v27

    .line 407
    move-object/from16 v27, v29

    .line 409
    move-object/from16 v29, v31

    .line 411
    move-object/from16 v31, v33

    .line 413
    move-object/from16 v33, v35

    .line 415
    move-object/from16 v35, v37

    .line 417
    filled-new-array/range {v1 .. v36}, [Lkotlin/Pair;

    .line 420
    move-result-object v0

    .line 421
    invoke-static {v0}, Lkotlin/collections/MapsKt;->M([Lkotlin/Pair;)Ljava/util/HashMap;

    .line 424
    move-result-object v0

    .line 425
    sput-object v0, Landroidx/compose/ui/autofill/e;->a:Ljava/util/HashMap;

    .line 427
    return-void
.end method

.method private static synthetic a()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static final b(Landroidx/compose/ui/autofill/v;)Ljava/lang/String;
    .locals 1
    .param p0    # Landroidx/compose/ui/autofill/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/autofill/e;->a:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/String;

    .line 9
    if-eqz p0, :cond_0

    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 14
    const-string v0, "Unsupported autofill type"

    .line 16
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 19
    throw p0
.end method

.method public static synthetic c(Landroidx/compose/ui/autofill/v;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
