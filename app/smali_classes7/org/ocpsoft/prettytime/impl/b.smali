.class public Lorg/ocpsoft/prettytime/impl/b;
.super Lorg/ocpsoft/prettytime/format/a;
.source "ResourcesTimeFormat.java"

# interfaces
.implements Lorg/ocpsoft/prettytime/TimeFormat;
.implements Lorg/ocpsoft/prettytime/LocaleAware;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lorg/ocpsoft/prettytime/format/a;",
        "Lorg/ocpsoft/prettytime/TimeFormat;",
        "Lorg/ocpsoft/prettytime/LocaleAware<",
        "Lorg/ocpsoft/prettytime/impl/b;",
        ">;"
    }
.end annotation


# instance fields
.field private final r:Lorg/ocpsoft/prettytime/impl/ResourcesTimeUnit;

.field private s:Lorg/ocpsoft/prettytime/TimeFormat;

.field private t:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lorg/ocpsoft/prettytime/impl/ResourcesTimeUnit;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lorg/ocpsoft/prettytime/format/a;-><init>()V

    .line 2
    iput-object p1, p0, Lorg/ocpsoft/prettytime/impl/b;->r:Lorg/ocpsoft/prettytime/impl/ResourcesTimeUnit;

    return-void
.end method

.method public constructor <init>(Lorg/ocpsoft/prettytime/impl/ResourcesTimeUnit;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 3
    invoke-direct {p0}, Lorg/ocpsoft/prettytime/format/a;-><init>()V

    .line 4
    iput-object p1, p0, Lorg/ocpsoft/prettytime/impl/b;->r:Lorg/ocpsoft/prettytime/impl/ResourcesTimeUnit;

    .line 5
    iput-object p2, p0, Lorg/ocpsoft/prettytime/impl/b;->t:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public a(Lorg/ocpsoft/prettytime/Duration;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/ocpsoft/prettytime/impl/b;->s:Lorg/ocpsoft/prettytime/TimeFormat;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-super {p0, p1, p2}, Lorg/ocpsoft/prettytime/format/a;->a(Lorg/ocpsoft/prettytime/Duration;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    invoke-interface {v0, p1, p2}, Lorg/ocpsoft/prettytime/TimeFormat;->a(Lorg/ocpsoft/prettytime/Duration;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public b(Lorg/ocpsoft/prettytime/Duration;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/ocpsoft/prettytime/impl/b;->s:Lorg/ocpsoft/prettytime/TimeFormat;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-super {p0, p1}, Lorg/ocpsoft/prettytime/format/a;->b(Lorg/ocpsoft/prettytime/Duration;)Ljava/lang/String;

    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    invoke-interface {v0, p1}, Lorg/ocpsoft/prettytime/TimeFormat;->b(Lorg/ocpsoft/prettytime/Duration;)Ljava/lang/String;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public c(Lorg/ocpsoft/prettytime/Duration;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/ocpsoft/prettytime/impl/b;->s:Lorg/ocpsoft/prettytime/TimeFormat;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-virtual {p0, p1, p2}, Lorg/ocpsoft/prettytime/impl/b;->a(Lorg/ocpsoft/prettytime/Duration;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    invoke-interface {v0, p1, p2}, Lorg/ocpsoft/prettytime/TimeFormat;->c(Lorg/ocpsoft/prettytime/Duration;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public d(Lorg/ocpsoft/prettytime/Duration;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/ocpsoft/prettytime/impl/b;->s:Lorg/ocpsoft/prettytime/TimeFormat;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-super {p0, p1}, Lorg/ocpsoft/prettytime/format/a;->d(Lorg/ocpsoft/prettytime/Duration;)Ljava/lang/String;

    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    invoke-interface {v0, p1}, Lorg/ocpsoft/prettytime/TimeFormat;->d(Lorg/ocpsoft/prettytime/Duration;)Ljava/lang/String;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public bridge synthetic setLocale(Ljava/util/Locale;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lorg/ocpsoft/prettytime/impl/b;->z(Ljava/util/Locale;)Lorg/ocpsoft/prettytime/impl/b;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public z(Ljava/util/Locale;)Lorg/ocpsoft/prettytime/impl/b;
    .locals 6

    .prologue
    .line 1
    const-string v0, "PastSingularName"

    .line 3
    const-string v1, "PastPluralName"

    .line 5
    const-string v2, "FutureSingularName"

    .line 7
    const-string v3, "FuturePluralName"

    .line 9
    iget-object v4, p0, Lorg/ocpsoft/prettytime/impl/b;->t:Ljava/lang/String;

    .line 11
    const/4 v5, 0x0

    .line 12
    if-eqz v4, :cond_0

    .line 14
    :try_start_0
    invoke-static {v4, p1}, Ljava/util/ResourceBundle;->getBundle(Ljava/lang/String;Ljava/util/Locale;)Ljava/util/ResourceBundle;

    .line 17
    move-result-object v4
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    goto :goto_0

    .line 19
    :catch_0
    :cond_0
    move-object v4, v5

    .line 20
    :goto_0
    if-nez v4, :cond_1

    .line 22
    iget-object v4, p0, Lorg/ocpsoft/prettytime/impl/b;->r:Lorg/ocpsoft/prettytime/impl/ResourcesTimeUnit;

    .line 24
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    const-string v4, "org.ocpsoft.prettytime.i18n.Resources"

    .line 29
    invoke-static {v4, p1}, Ljava/util/ResourceBundle;->getBundle(Ljava/lang/String;Ljava/util/Locale;)Ljava/util/ResourceBundle;

    .line 32
    move-result-object v4

    .line 33
    :cond_1
    instance-of p1, v4, Lorg/ocpsoft/prettytime/impl/c;

    .line 35
    if-eqz p1, :cond_2

    .line 37
    move-object p1, v4

    .line 38
    check-cast p1, Lorg/ocpsoft/prettytime/impl/c;

    .line 40
    iget-object v5, p0, Lorg/ocpsoft/prettytime/impl/b;->r:Lorg/ocpsoft/prettytime/impl/ResourcesTimeUnit;

    .line 42
    invoke-interface {p1, v5}, Lorg/ocpsoft/prettytime/impl/c;->a(Lorg/ocpsoft/prettytime/TimeUnit;)Lorg/ocpsoft/prettytime/TimeFormat;

    .line 45
    move-result-object p1

    .line 46
    if-eqz p1, :cond_3

    .line 48
    iput-object p1, p0, Lorg/ocpsoft/prettytime/impl/b;->s:Lorg/ocpsoft/prettytime/TimeFormat;

    .line 50
    goto :goto_1

    .line 51
    :cond_2
    iput-object v5, p0, Lorg/ocpsoft/prettytime/impl/b;->s:Lorg/ocpsoft/prettytime/TimeFormat;

    .line 53
    :cond_3
    :goto_1
    iget-object p1, p0, Lorg/ocpsoft/prettytime/impl/b;->s:Lorg/ocpsoft/prettytime/TimeFormat;

    .line 55
    if-nez p1, :cond_4

    .line 57
    iget-object p1, p0, Lorg/ocpsoft/prettytime/impl/b;->r:Lorg/ocpsoft/prettytime/impl/ResourcesTimeUnit;

    .line 59
    invoke-virtual {p1}, Lorg/ocpsoft/prettytime/impl/ResourcesTimeUnit;->e()Ljava/lang/String;

    .line 62
    move-result-object p1

    .line 63
    const-string v5, "Pattern"

    .line 65
    invoke-virtual {p1, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {v4, p1}, Ljava/util/ResourceBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 72
    move-result-object p1

    .line 73
    invoke-virtual {p0, p1}, Lorg/ocpsoft/prettytime/format/a;->v(Ljava/lang/String;)Lorg/ocpsoft/prettytime/format/a;

    .line 76
    iget-object p1, p0, Lorg/ocpsoft/prettytime/impl/b;->r:Lorg/ocpsoft/prettytime/impl/ResourcesTimeUnit;

    .line 78
    invoke-virtual {p1}, Lorg/ocpsoft/prettytime/impl/ResourcesTimeUnit;->e()Ljava/lang/String;

    .line 81
    move-result-object p1

    .line 82
    const-string v5, "FuturePrefix"

    .line 84
    invoke-virtual {p1, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 87
    move-result-object p1

    .line 88
    invoke-virtual {v4, p1}, Ljava/util/ResourceBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 91
    move-result-object p1

    .line 92
    invoke-virtual {p0, p1}, Lorg/ocpsoft/prettytime/format/a;->o(Ljava/lang/String;)Lorg/ocpsoft/prettytime/format/a;

    .line 95
    iget-object p1, p0, Lorg/ocpsoft/prettytime/impl/b;->r:Lorg/ocpsoft/prettytime/impl/ResourcesTimeUnit;

    .line 97
    invoke-virtual {p1}, Lorg/ocpsoft/prettytime/impl/ResourcesTimeUnit;->e()Ljava/lang/String;

    .line 100
    move-result-object p1

    .line 101
    const-string v5, "FutureSuffix"

    .line 103
    invoke-virtual {p1, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {v4, p1}, Ljava/util/ResourceBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 110
    move-result-object p1

    .line 111
    invoke-virtual {p0, p1}, Lorg/ocpsoft/prettytime/format/a;->q(Ljava/lang/String;)Lorg/ocpsoft/prettytime/format/a;

    .line 114
    iget-object p1, p0, Lorg/ocpsoft/prettytime/impl/b;->r:Lorg/ocpsoft/prettytime/impl/ResourcesTimeUnit;

    .line 116
    invoke-virtual {p1}, Lorg/ocpsoft/prettytime/impl/ResourcesTimeUnit;->e()Ljava/lang/String;

    .line 119
    move-result-object p1

    .line 120
    const-string v5, "PastPrefix"

    .line 122
    invoke-virtual {p1, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 125
    move-result-object p1

    .line 126
    invoke-virtual {v4, p1}, Ljava/util/ResourceBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 129
    move-result-object p1

    .line 130
    invoke-virtual {p0, p1}, Lorg/ocpsoft/prettytime/format/a;->s(Ljava/lang/String;)Lorg/ocpsoft/prettytime/format/a;

    .line 133
    iget-object p1, p0, Lorg/ocpsoft/prettytime/impl/b;->r:Lorg/ocpsoft/prettytime/impl/ResourcesTimeUnit;

    .line 135
    invoke-virtual {p1}, Lorg/ocpsoft/prettytime/impl/ResourcesTimeUnit;->e()Ljava/lang/String;

    .line 138
    move-result-object p1

    .line 139
    const-string v5, "PastSuffix"

    .line 141
    invoke-virtual {p1, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 144
    move-result-object p1

    .line 145
    invoke-virtual {v4, p1}, Ljava/util/ResourceBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 148
    move-result-object p1

    .line 149
    invoke-virtual {p0, p1}, Lorg/ocpsoft/prettytime/format/a;->u(Ljava/lang/String;)Lorg/ocpsoft/prettytime/format/a;

    .line 152
    iget-object p1, p0, Lorg/ocpsoft/prettytime/impl/b;->r:Lorg/ocpsoft/prettytime/impl/ResourcesTimeUnit;

    .line 154
    invoke-virtual {p1}, Lorg/ocpsoft/prettytime/impl/ResourcesTimeUnit;->e()Ljava/lang/String;

    .line 157
    move-result-object p1

    .line 158
    const-string v5, "SingularName"

    .line 160
    invoke-virtual {p1, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 163
    move-result-object p1

    .line 164
    invoke-virtual {v4, p1}, Ljava/util/ResourceBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 167
    move-result-object p1

    .line 168
    invoke-virtual {p0, p1}, Lorg/ocpsoft/prettytime/format/a;->y(Ljava/lang/String;)Lorg/ocpsoft/prettytime/format/a;

    .line 171
    iget-object p1, p0, Lorg/ocpsoft/prettytime/impl/b;->r:Lorg/ocpsoft/prettytime/impl/ResourcesTimeUnit;

    .line 173
    invoke-virtual {p1}, Lorg/ocpsoft/prettytime/impl/ResourcesTimeUnit;->e()Ljava/lang/String;

    .line 176
    move-result-object p1

    .line 177
    const-string v5, "PluralName"

    .line 179
    invoke-virtual {p1, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 182
    move-result-object p1

    .line 183
    invoke-virtual {v4, p1}, Ljava/util/ResourceBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 186
    move-result-object p1

    .line 187
    invoke-virtual {p0, p1}, Lorg/ocpsoft/prettytime/format/a;->w(Ljava/lang/String;)Lorg/ocpsoft/prettytime/format/a;

    .line 190
    :try_start_1
    iget-object p1, p0, Lorg/ocpsoft/prettytime/impl/b;->r:Lorg/ocpsoft/prettytime/impl/ResourcesTimeUnit;

    .line 192
    invoke-virtual {p1}, Lorg/ocpsoft/prettytime/impl/ResourcesTimeUnit;->e()Ljava/lang/String;

    .line 195
    move-result-object p1

    .line 196
    invoke-virtual {p1, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 199
    move-result-object p1

    .line 200
    invoke-virtual {v4, p1}, Ljava/util/ResourceBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 203
    move-result-object p1

    .line 204
    invoke-virtual {p0, p1}, Lorg/ocpsoft/prettytime/format/a;->n(Ljava/lang/String;)Lorg/ocpsoft/prettytime/format/a;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 207
    :catch_1
    :try_start_2
    iget-object p1, p0, Lorg/ocpsoft/prettytime/impl/b;->r:Lorg/ocpsoft/prettytime/impl/ResourcesTimeUnit;

    .line 209
    invoke-virtual {p1}, Lorg/ocpsoft/prettytime/impl/ResourcesTimeUnit;->e()Ljava/lang/String;

    .line 212
    move-result-object p1

    .line 213
    invoke-virtual {p1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 216
    move-result-object p1

    .line 217
    invoke-virtual {v4, p1}, Ljava/util/ResourceBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 220
    move-result-object p1

    .line 221
    invoke-virtual {p0, p1}, Lorg/ocpsoft/prettytime/format/a;->p(Ljava/lang/String;)Lorg/ocpsoft/prettytime/format/a;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 224
    :catch_2
    :try_start_3
    iget-object p1, p0, Lorg/ocpsoft/prettytime/impl/b;->r:Lorg/ocpsoft/prettytime/impl/ResourcesTimeUnit;

    .line 226
    invoke-virtual {p1}, Lorg/ocpsoft/prettytime/impl/ResourcesTimeUnit;->e()Ljava/lang/String;

    .line 229
    move-result-object p1

    .line 230
    invoke-virtual {p1, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 233
    move-result-object p1

    .line 234
    invoke-virtual {v4, p1}, Ljava/util/ResourceBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 237
    move-result-object p1

    .line 238
    invoke-virtual {p0, p1}, Lorg/ocpsoft/prettytime/format/a;->r(Ljava/lang/String;)Lorg/ocpsoft/prettytime/format/a;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    .line 241
    :catch_3
    :try_start_4
    iget-object p1, p0, Lorg/ocpsoft/prettytime/impl/b;->r:Lorg/ocpsoft/prettytime/impl/ResourcesTimeUnit;

    .line 243
    invoke-virtual {p1}, Lorg/ocpsoft/prettytime/impl/ResourcesTimeUnit;->e()Ljava/lang/String;

    .line 246
    move-result-object p1

    .line 247
    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 250
    move-result-object p1

    .line 251
    invoke-virtual {v4, p1}, Ljava/util/ResourceBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 254
    move-result-object p1

    .line 255
    invoke-virtual {p0, p1}, Lorg/ocpsoft/prettytime/format/a;->t(Ljava/lang/String;)Lorg/ocpsoft/prettytime/format/a;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_4

    .line 258
    :catch_4
    :cond_4
    return-object p0
.end method
