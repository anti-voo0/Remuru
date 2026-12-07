.class public final Lnet/time4j/calendar/service/d;
.super Ljava/lang/Object;
.source "GenericTextProviderSPI.java"

# interfaces
.implements Lnet/time4j/format/w;


# static fields
.field private static final a:[Ljava/lang/String;

.field private static final b:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final c:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final d:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/util/Locale;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/String;

    .line 4
    sput-object v0, Lnet/time4j/calendar/service/d;->a:[Ljava/lang/String;

    .line 6
    const-string v0, "calendar/names/generic/generic"

    .line 8
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 10
    invoke-static {v0, v1}, Lnet/time4j/i18n/e;->i(Ljava/lang/String;Ljava/util/Locale;)Lnet/time4j/i18n/e;

    .line 13
    move-result-object v0

    .line 14
    const-string v1, "languages"

    .line 16
    invoke-virtual {v0, v1}, Lnet/time4j/i18n/e;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    move-result-object v0

    .line 20
    const-string v1, " "

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 25
    move-result-object v0

    .line 26
    new-instance v1, Ljava/util/HashSet;

    .line 28
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 31
    invoke-static {v1, v0}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    .line 34
    const-string v0, ""

    .line 36
    invoke-virtual {v1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 39
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 42
    move-result-object v0

    .line 43
    sput-object v0, Lnet/time4j/calendar/service/d;->c:Ljava/util/Set;

    .line 45
    new-instance v1, Ljava/util/HashSet;

    .line 47
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 50
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 53
    move-result-object v0

    .line 54
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    move-result v2

    .line 58
    if-eqz v2, :cond_1

    .line 60
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    move-result-object v2

    .line 64
    check-cast v2, Ljava/lang/String;

    .line 66
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 69
    move-result v3

    .line 70
    if-eqz v3, :cond_0

    .line 72
    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 74
    invoke-virtual {v1, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 77
    goto :goto_0

    .line 78
    :cond_0
    new-instance v3, Ljava/util/Locale;

    .line 80
    invoke-direct {v3, v2}, Ljava/util/Locale;-><init>(Ljava/lang/String;)V

    .line 83
    invoke-virtual {v1, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 86
    goto :goto_0

    .line 87
    :cond_1
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 90
    move-result-object v0

    .line 91
    sput-object v0, Lnet/time4j/calendar/service/d;->d:Ljava/util/Set;

    .line 93
    new-instance v0, Ljava/util/HashSet;

    .line 95
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 98
    const-string v1, "buddhist"

    .line 100
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 103
    const-string v1, "chinese"

    .line 105
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 108
    const-string v1, "coptic"

    .line 110
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 113
    const-string v1, "dangi"

    .line 115
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 118
    const-string v1, "ethiopic"

    .line 120
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 123
    const-string v1, "frenchrev"

    .line 125
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 128
    const-string v1, "hindu"

    .line 130
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 133
    const-string v1, "generic"

    .line 135
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 138
    const-string v1, "hebrew"

    .line 140
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 143
    const-string v1, "indian"

    .line 145
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 148
    const-string v1, "islamic"

    .line 150
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 153
    const-string v1, "japanese"

    .line 155
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 158
    const-string v1, "juche"

    .line 160
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 163
    const-string v1, "persian"

    .line 165
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 168
    const-string v1, "roc"

    .line 170
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 173
    const-string v1, "vietnam"

    .line 175
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 178
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 181
    move-result-object v0

    .line 182
    sput-object v0, Lnet/time4j/calendar/service/d;->b:Ljava/util/Set;

    .line 184
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method private static b(Ljava/lang/String;)I
    .locals 1

    .prologue
    .line 1
    const-string v0, "hindu"

    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const/4 p0, 0x6

    .line 10
    return p0

    .line 11
    :cond_0
    const-string v0, "ethiopic"

    .line 13
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_2

    .line 19
    const-string v0, "generic"

    .line 21
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_2

    .line 27
    const-string v0, "roc"

    .line 29
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_2

    .line 35
    const-string v0, "buddhist"

    .line 37
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_2

    .line 43
    const-string v0, "korean"

    .line 45
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    move-result p0

    .line 49
    if-eqz p0, :cond_1

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    const/4 p0, 0x1

    .line 53
    return p0

    .line 54
    :cond_2
    :goto_0
    const/4 p0, 0x2

    .line 55
    return p0
.end method

.method private static g(Ljava/lang/String;)I
    .locals 1

    .prologue
    .line 1
    const-string v0, "coptic"

    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    const-string v0, "ethiopic"

    .line 11
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 17
    const-string v0, "generic"

    .line 19
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 25
    const-string v0, "hebrew"

    .line 27
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/16 p0, 0xc

    .line 36
    return p0

    .line 37
    :cond_1
    :goto_0
    const/16 p0, 0xd

    .line 39
    return p0
.end method

.method static j(Ljava/lang/String;Ljava/util/Locale;)Lnet/time4j/i18n/e;
    .locals 2

    .prologue
    .line 1
    const-string v0, "calendar/names/"

    .line 3
    const-string v1, "/"

    .line 5
    invoke-static {v0, p0, v1, p0}, Landroidx/camera/core/impl/utils/m;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    move-result-object p0

    .line 9
    sget-object v0, Lnet/time4j/calendar/service/d;->c:Ljava/util/Set;

    .line 11
    invoke-static {p1}, Lnet/time4j/i18n/d;->a(Ljava/util/Locale;)Ljava/lang/String;

    .line 14
    move-result-object v1

    .line 15
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    sget-object p1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 24
    :goto_0
    invoke-static {p0, p1}, Lnet/time4j/i18n/e;->i(Ljava/lang/String;Ljava/util/Locale;)Lnet/time4j/i18n/e;

    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method private static m()Ljava/lang/ClassLoader;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lnet/time4j/calendar/service/d;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private static n(Lnet/time4j/i18n/e;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    const-string v0, "useShortKeys"

    .line 3
    invoke-virtual {p0, v0}, Lnet/time4j/i18n/e;->c(Ljava/lang/String;)Z

    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 9
    invoke-virtual {p0, v0}, Lnet/time4j/i18n/e;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    move-result-object p0

    .line 13
    const-string v0, "true"

    .line 15
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_0

    .line 21
    const/4 p0, 0x0

    .line 22
    const/4 v0, 0x1

    .line 23
    invoke-virtual {p1, p0, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_0
    return-object p1
.end method

.method private static o(Lnet/time4j/i18n/e;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lnet/time4j/format/x;Lnet/time4j/format/m;ZI)[Ljava/lang/String;
    .locals 7

    .prologue
    .line 1
    new-array v0, p3, [Ljava/lang/String;

    .line 3
    invoke-virtual {p4}, Ljava/lang/String;->length()I

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    if-ne v1, v3, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move v3, v2

    .line 13
    :goto_0
    move v1, v2

    .line 14
    :goto_1
    if-ge v1, p3, :cond_8

    .line 16
    new-instance v4, Ljava/lang/StringBuilder;

    .line 18
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    invoke-virtual {v4, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    const/16 v5, 0x28

    .line 26
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 29
    if-eqz v3, :cond_2

    .line 31
    invoke-virtual {p5}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 34
    move-result-object v5

    .line 35
    invoke-virtual {v5, v2}, Ljava/lang/String;->charAt(I)C

    .line 38
    move-result v5

    .line 39
    sget-object v6, Lnet/time4j/format/m;->STANDALONE:Lnet/time4j/format/m;

    .line 41
    if-eq p6, v6, :cond_1

    .line 43
    invoke-static {v5}, Ljava/lang/Character;->toLowerCase(C)C

    .line 46
    move-result v5

    .line 47
    :cond_1
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    invoke-virtual {p5}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 54
    move-result-object v5

    .line 55
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    sget-object v5, Lnet/time4j/format/m;->STANDALONE:Lnet/time4j/format/m;

    .line 60
    if-ne p6, v5, :cond_3

    .line 62
    const/16 v5, 0x7c

    .line 64
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 67
    invoke-virtual {p6}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 70
    move-result-object v5

    .line 71
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    :cond_3
    if-eqz p7, :cond_4

    .line 76
    const-string v5, "|LEAP"

    .line 78
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    :cond_4
    :goto_2
    const-string v5, ")_"

    .line 83
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    add-int v5, v1, p8

    .line 88
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 91
    if-eqz p7, :cond_5

    .line 93
    const/4 v5, 0x6

    .line 94
    if-ne v1, v5, :cond_5

    .line 96
    const-string v5, "hebrew"

    .line 98
    invoke-virtual {p1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 101
    move-result v5

    .line 102
    if-eqz v5, :cond_5

    .line 104
    const/16 v5, 0x4c

    .line 106
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 109
    :cond_5
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 112
    move-result-object v4

    .line 113
    invoke-virtual {p0, v4}, Lnet/time4j/i18n/e;->c(Ljava/lang/String;)Z

    .line 116
    move-result v5

    .line 117
    if-eqz v5, :cond_7

    .line 119
    invoke-virtual {p0, v4}, Lnet/time4j/i18n/e;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 122
    move-result-object v4

    .line 123
    if-eqz p7, :cond_6

    .line 125
    const-string v5, "chinese"

    .line 127
    invoke-virtual {p1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 130
    move-result v5

    .line 131
    if-eqz v5, :cond_6

    .line 133
    invoke-static {v4, p2, p5, p6}, Lnet/time4j/calendar/service/d;->p(Ljava/lang/String;Ljava/lang/String;Lnet/time4j/format/x;Lnet/time4j/format/m;)Ljava/lang/String;

    .line 136
    move-result-object v4

    .line 137
    :cond_6
    aput-object v4, v0, v1

    .line 139
    add-int/lit8 v1, v1, 0x1

    .line 141
    goto :goto_1

    .line 142
    :cond_7
    const/4 p0, 0x0

    .line 143
    return-object p0

    .line 144
    :cond_8
    return-object v0
.end method

.method private static p(Ljava/lang/String;Ljava/lang/String;Lnet/time4j/format/x;Lnet/time4j/format/m;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    const-string v0, "en"

    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    const-string v1, "i"

    .line 9
    if-eqz v0, :cond_1

    .line 11
    sget-object p1, Lnet/time4j/format/x;->NARROW:Lnet/time4j/format/x;

    .line 13
    if-ne p2, p1, :cond_0

    .line 15
    invoke-static {v1, p0}, Landroidx/camera/camera2/internal/q2;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_0
    const-string p1, "(leap) "

    .line 22
    invoke-static {p1, p0}, Landroidx/camera/camera2/internal/q2;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :cond_1
    const-string v0, "de"

    .line 29
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_9

    .line 35
    const-string v0, "es"

    .line 37
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_9

    .line 43
    const-string v0, "fr"

    .line 45
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_9

    .line 51
    const-string v0, "it"

    .line 53
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    move-result v0

    .line 57
    if-nez v0, :cond_9

    .line 59
    const-string v0, "pt"

    .line 61
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    move-result v0

    .line 65
    if-nez v0, :cond_9

    .line 67
    const-string v0, "ro"

    .line 69
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_2

    .line 75
    goto :goto_1

    .line 76
    :cond_2
    const-string v0, "ja"

    .line 78
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    move-result v0

    .line 82
    const-string v1, "\u958f"

    .line 84
    if-eqz v0, :cond_3

    .line 86
    invoke-static {v1, p0}, Landroidx/camera/camera2/internal/q2;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 89
    move-result-object p0

    .line 90
    return-object p0

    .line 91
    :cond_3
    const-string v0, "ko"

    .line 93
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 96
    move-result v0

    .line 97
    if-eqz v0, :cond_4

    .line 99
    const-string p1, "\uc724"

    .line 101
    invoke-static {p1, p0}, Landroidx/camera/camera2/internal/q2;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 104
    move-result-object p0

    .line 105
    return-object p0

    .line 106
    :cond_4
    const-string v0, "zh"

    .line 108
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 111
    move-result v0

    .line 112
    if-eqz v0, :cond_5

    .line 114
    invoke-static {v1, p0}, Landroidx/camera/camera2/internal/q2;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 117
    move-result-object p0

    .line 118
    return-object p0

    .line 119
    :cond_5
    const-string v0, "vi"

    .line 121
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 124
    move-result p1

    .line 125
    if-eqz p1, :cond_8

    .line 127
    sget-object p1, Lnet/time4j/format/x;->NARROW:Lnet/time4j/format/x;

    .line 129
    if-ne p2, p1, :cond_6

    .line 131
    const-string p1, "n"

    .line 133
    invoke-static {p0, p1}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 136
    move-result-object p0

    .line 137
    return-object p0

    .line 138
    :cond_6
    invoke-static {p0}, Landroidx/compose/material3/ob;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    move-result-object p0

    .line 142
    sget-object p1, Lnet/time4j/format/m;->STANDALONE:Lnet/time4j/format/m;

    .line 144
    if-ne p3, p1, :cond_7

    .line 146
    const-string p1, " Nhu\u1eadn"

    .line 148
    goto :goto_0

    .line 149
    :cond_7
    const-string p1, " nhu\u1eadn"

    .line 151
    :goto_0
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 157
    move-result-object p0

    .line 158
    return-object p0

    .line 159
    :cond_8
    const-string p1, "*"

    .line 161
    invoke-static {p1, p0}, Landroidx/camera/camera2/internal/q2;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 164
    move-result-object p0

    .line 165
    return-object p0

    .line 166
    :cond_9
    :goto_1
    sget-object p1, Lnet/time4j/format/x;->NARROW:Lnet/time4j/format/x;

    .line 168
    if-ne p2, p1, :cond_a

    .line 170
    invoke-static {v1, p0}, Landroidx/camera/camera2/internal/q2;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 173
    move-result-object p0

    .line 174
    return-object p0

    .line 175
    :cond_a
    const-string p1, "(i) "

    .line 177
    invoke-static {p1, p0}, Landroidx/camera/camera2/internal/q2;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 180
    move-result-object p0

    .line 181
    return-object p0
.end method


# virtual methods
.method public a()[Ljava/util/Locale;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/service/d;->d:Ljava/util/Set;

    .line 3
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 6
    move-result v1

    .line 7
    new-array v1, v1, [Ljava/util/Locale;

    .line 9
    invoke-interface {v0, v1}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, [Ljava/util/Locale;

    .line 15
    return-object v0
.end method

.method public c(Ljava/lang/String;Ljava/util/Locale;Lnet/time4j/format/x;Lnet/time4j/format/m;)[Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    sget-object p1, Lnet/time4j/calendar/service/d;->a:[Ljava/lang/String;

    .line 3
    return-object p1
.end method

.method public d(Ljava/util/Locale;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public e(Ljava/lang/String;Ljava/util/Locale;Lnet/time4j/format/x;Lnet/time4j/format/m;)[Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    sget-object p1, Lnet/time4j/calendar/service/d;->a:[Ljava/lang/String;

    .line 3
    return-object p1
.end method

.method public f(Ljava/lang/String;Ljava/util/Locale;Lnet/time4j/format/x;Lnet/time4j/format/m;Z)[Ljava/lang/String;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    move-object/from16 v1, p3

    .line 5
    move-object/from16 v6, p4

    .line 7
    const-string v2, "roc"

    .line 9
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    move-result v2

    .line 13
    if-nez v2, :cond_b

    .line 15
    const-string v2, "buddhist"

    .line 17
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_0

    .line 23
    goto/16 :goto_4

    .line 25
    :cond_0
    const-string v2, "japanese"

    .line 27
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_1

    .line 33
    const-string v14, "12"

    .line 35
    const-string v15, "13"

    .line 37
    const-string v3, "1"

    .line 39
    const-string v4, "2"

    .line 41
    const-string v5, "3"

    .line 43
    const-string v6, "4"

    .line 45
    const-string v7, "5"

    .line 47
    const-string v8, "6"

    .line 49
    const-string v9, "7"

    .line 51
    const-string v10, "8"

    .line 53
    const-string v11, "9"

    .line 55
    const-string v12, "10"

    .line 57
    const-string v13, "11"

    .line 59
    filled-new-array/range {v3 .. v15}, [Ljava/lang/String;

    .line 62
    move-result-object v0

    .line 63
    return-object v0

    .line 64
    :cond_1
    const-string v2, "dangi"

    .line 66
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    move-result v2

    .line 70
    if-nez v2, :cond_5

    .line 72
    const-string v2, "vietnam"

    .line 74
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 77
    move-result v2

    .line 78
    if-eqz v2, :cond_2

    .line 80
    goto :goto_1

    .line 81
    :cond_2
    const-string v2, "hindu"

    .line 83
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    move-result v2

    .line 87
    if-eqz v2, :cond_4

    .line 89
    const-string v0, "indian"

    .line 91
    :cond_3
    :goto_0
    move-object/from16 v9, p2

    .line 93
    move-object v2, v0

    .line 94
    goto :goto_2

    .line 95
    :cond_4
    const-string v2, "juche"

    .line 97
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 100
    move-result v2

    .line 101
    if-eqz v2, :cond_3

    .line 103
    invoke-static/range {p2 .. p2}, Lnet/time4j/format/b;->f(Ljava/util/Locale;)Lnet/time4j/format/b;

    .line 106
    move-result-object v0

    .line 107
    invoke-virtual {v0, v1, v6}, Lnet/time4j/format/b;->n(Lnet/time4j/format/x;Lnet/time4j/format/m;)Lnet/time4j/format/u;

    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v0}, Lnet/time4j/format/u;->b()Ljava/util/List;

    .line 114
    move-result-object v0

    .line 115
    const/16 v1, 0xc

    .line 117
    new-array v1, v1, [Ljava/lang/String;

    .line 119
    invoke-interface {v0, v1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 122
    move-result-object v0

    .line 123
    check-cast v0, [Ljava/lang/String;

    .line 125
    return-object v0

    .line 126
    :cond_5
    :goto_1
    const-string v0, "chinese"

    .line 128
    goto :goto_0

    .line 129
    :goto_2
    invoke-static {v2, v9}, Lnet/time4j/calendar/service/d;->j(Ljava/lang/String;Ljava/util/Locale;)Lnet/time4j/i18n/e;

    .line 132
    move-result-object v0

    .line 133
    sget-object v3, Lnet/time4j/format/x;->SHORT:Lnet/time4j/format/x;

    .line 135
    if-ne v1, v3, :cond_6

    .line 137
    sget-object v1, Lnet/time4j/format/x;->ABBREVIATED:Lnet/time4j/format/x;

    .line 139
    :cond_6
    move-object v4, v1

    .line 140
    const-string v1, "MONTH_OF_YEAR"

    .line 142
    invoke-static {v0, v1}, Lnet/time4j/calendar/service/d;->n(Lnet/time4j/i18n/e;Ljava/lang/String;)Ljava/lang/String;

    .line 145
    move-result-object v1

    .line 146
    move-object v5, v4

    .line 147
    move-object v4, v1

    .line 148
    move-object v1, v2

    .line 149
    invoke-virtual {v9}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 152
    move-result-object v2

    .line 153
    invoke-static {v1}, Lnet/time4j/calendar/service/d;->g(Ljava/lang/String;)I

    .line 156
    move-result v3

    .line 157
    const/4 v8, 0x1

    .line 158
    move/from16 v7, p5

    .line 160
    invoke-static/range {v0 .. v8}, Lnet/time4j/calendar/service/d;->o(Lnet/time4j/i18n/e;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lnet/time4j/format/x;Lnet/time4j/format/m;ZI)[Ljava/lang/String;

    .line 163
    move-result-object v0

    .line 164
    move-object v2, v1

    .line 165
    move-object v4, v5

    .line 166
    if-nez v0, :cond_9

    .line 168
    sget-object v5, Lnet/time4j/format/m;->STANDALONE:Lnet/time4j/format/m;

    .line 170
    if-ne v6, v5, :cond_7

    .line 172
    sget-object v1, Lnet/time4j/format/x;->NARROW:Lnet/time4j/format/x;

    .line 174
    if-eq v4, v1, :cond_9

    .line 176
    sget-object v5, Lnet/time4j/format/m;->FORMAT:Lnet/time4j/format/m;

    .line 178
    move-object/from16 v1, p0

    .line 180
    move/from16 v6, p5

    .line 182
    move-object v3, v9

    .line 183
    invoke-virtual/range {v1 .. v6}, Lnet/time4j/calendar/service/d;->f(Ljava/lang/String;Ljava/util/Locale;Lnet/time4j/format/x;Lnet/time4j/format/m;Z)[Ljava/lang/String;

    .line 186
    move-result-object v0

    .line 187
    goto :goto_3

    .line 188
    :cond_7
    sget-object v1, Lnet/time4j/format/x;->ABBREVIATED:Lnet/time4j/format/x;

    .line 190
    if-ne v4, v1, :cond_8

    .line 192
    sget-object v4, Lnet/time4j/format/x;->WIDE:Lnet/time4j/format/x;

    .line 194
    sget-object v5, Lnet/time4j/format/m;->FORMAT:Lnet/time4j/format/m;

    .line 196
    move-object/from16 v1, p0

    .line 198
    move-object/from16 v3, p2

    .line 200
    move/from16 v6, p5

    .line 202
    invoke-virtual/range {v1 .. v6}, Lnet/time4j/calendar/service/d;->f(Ljava/lang/String;Ljava/util/Locale;Lnet/time4j/format/x;Lnet/time4j/format/m;Z)[Ljava/lang/String;

    .line 205
    move-result-object v0

    .line 206
    goto :goto_3

    .line 207
    :cond_8
    sget-object v1, Lnet/time4j/format/x;->NARROW:Lnet/time4j/format/x;

    .line 209
    if-ne v4, v1, :cond_9

    .line 211
    move-object/from16 v1, p0

    .line 213
    move-object/from16 v3, p2

    .line 215
    move/from16 v6, p5

    .line 217
    invoke-virtual/range {v1 .. v6}, Lnet/time4j/calendar/service/d;->f(Ljava/lang/String;Ljava/util/Locale;Lnet/time4j/format/x;Lnet/time4j/format/m;Z)[Ljava/lang/String;

    .line 220
    move-result-object v0

    .line 221
    :cond_9
    :goto_3
    if-eqz v0, :cond_a

    .line 223
    return-object v0

    .line 224
    :cond_a
    new-instance v0, Ljava/util/MissingResourceException;

    .line 226
    const-class v1, Lnet/time4j/calendar/service/d;

    .line 228
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 231
    move-result-object v1

    .line 232
    invoke-virtual/range {p2 .. p2}, Ljava/util/Locale;->toString()Ljava/lang/String;

    .line 235
    move-result-object v2

    .line 236
    const-string v3, "Cannot find calendar month."

    .line 238
    invoke-direct {v0, v3, v1, v2}, Ljava/util/MissingResourceException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 241
    throw v0

    .line 242
    :cond_b
    :goto_4
    invoke-static/range {p2 .. p2}, Lnet/time4j/format/b;->f(Ljava/util/Locale;)Lnet/time4j/format/b;

    .line 245
    move-result-object v0

    .line 246
    invoke-virtual {v0, v1, v6}, Lnet/time4j/format/b;->n(Lnet/time4j/format/x;Lnet/time4j/format/m;)Lnet/time4j/format/u;

    .line 249
    move-result-object v0

    .line 250
    invoke-virtual {v0}, Lnet/time4j/format/u;->b()Ljava/util/List;

    .line 253
    move-result-object v0

    .line 254
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 257
    move-result v1

    .line 258
    new-array v1, v1, [Ljava/lang/String;

    .line 260
    invoke-interface {v0, v1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 263
    move-result-object v0

    .line 264
    check-cast v0, [Ljava/lang/String;

    .line 266
    return-object v0
.end method

.method public h(Ljava/lang/String;Ljava/util/Locale;Lnet/time4j/format/x;)[Ljava/lang/String;
    .locals 11

    .prologue
    .line 1
    const-string v0, "chinese"

    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_9

    .line 9
    const-string v0, "vietnam"

    .line 11
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    goto/16 :goto_2

    .line 19
    :cond_0
    const-string v0, "japanese"

    .line 21
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_2

    .line 27
    sget-object p1, Lnet/time4j/format/x;->NARROW:Lnet/time4j/format/x;

    .line 29
    if-ne p3, p1, :cond_1

    .line 31
    const-string p1, "S"

    .line 33
    const-string p2, "H"

    .line 35
    const-string p3, "M"

    .line 37
    const-string v0, "T"

    .line 39
    filled-new-array {p3, v0, p1, p2}, [Ljava/lang/String;

    .line 42
    move-result-object p1

    .line 43
    return-object p1

    .line 44
    :cond_1
    const-string p1, "Sh\u014dwa"

    .line 46
    const-string p2, "Heisei"

    .line 48
    const-string p3, "Meiji"

    .line 50
    const-string v0, "Taish\u014d"

    .line 52
    filled-new-array {p3, v0, p1, p2}, [Ljava/lang/String;

    .line 55
    move-result-object p1

    .line 56
    return-object p1

    .line 57
    :cond_2
    const-string v0, "dangi"

    .line 59
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    move-result v1

    .line 63
    if-nez v1, :cond_3

    .line 65
    const-string v1, "juche"

    .line 67
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_4

    .line 73
    :cond_3
    move-object v3, p1

    .line 74
    goto :goto_0

    .line 75
    :cond_4
    invoke-static {p1, p2}, Lnet/time4j/calendar/service/d;->j(Ljava/lang/String;Ljava/util/Locale;)Lnet/time4j/i18n/e;

    .line 78
    move-result-object v2

    .line 79
    sget-object v0, Lnet/time4j/format/x;->SHORT:Lnet/time4j/format/x;

    .line 81
    if-ne p3, v0, :cond_5

    .line 83
    sget-object p3, Lnet/time4j/format/x;->ABBREVIATED:Lnet/time4j/format/x;

    .line 85
    :cond_5
    move-object v7, p3

    .line 86
    invoke-virtual {p2}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 89
    move-result-object v4

    .line 90
    invoke-static {p1}, Lnet/time4j/calendar/service/d;->b(Ljava/lang/String;)I

    .line 93
    move-result v5

    .line 94
    const-string p3, "ERA"

    .line 96
    invoke-static {v2, p3}, Lnet/time4j/calendar/service/d;->n(Lnet/time4j/i18n/e;Ljava/lang/String;)Ljava/lang/String;

    .line 99
    move-result-object v6

    .line 100
    sget-object v8, Lnet/time4j/format/m;->FORMAT:Lnet/time4j/format/m;

    .line 102
    const/4 v9, 0x0

    .line 103
    const/4 v10, 0x0

    .line 104
    move-object v3, p1

    .line 105
    invoke-static/range {v2 .. v10}, Lnet/time4j/calendar/service/d;->o(Lnet/time4j/i18n/e;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lnet/time4j/format/x;Lnet/time4j/format/m;ZI)[Ljava/lang/String;

    .line 108
    move-result-object p1

    .line 109
    if-nez p1, :cond_6

    .line 111
    sget-object p3, Lnet/time4j/format/x;->ABBREVIATED:Lnet/time4j/format/x;

    .line 113
    if-eq v7, p3, :cond_6

    .line 115
    invoke-virtual {p0, v3, p2, p3}, Lnet/time4j/calendar/service/d;->h(Ljava/lang/String;Ljava/util/Locale;Lnet/time4j/format/x;)[Ljava/lang/String;

    .line 118
    move-result-object p1

    .line 119
    :cond_6
    if-eqz p1, :cond_7

    .line 121
    return-object p1

    .line 122
    :cond_7
    new-instance p1, Ljava/util/MissingResourceException;

    .line 124
    const-class p3, Lnet/time4j/calendar/service/d;

    .line 126
    invoke-virtual {p3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 129
    move-result-object p3

    .line 130
    invoke-virtual {p2}, Ljava/util/Locale;->toString()Ljava/lang/String;

    .line 133
    move-result-object p2

    .line 134
    const-string v0, "Cannot find calendar resource for era."

    .line 136
    invoke-direct {p1, v0, p3, p2}, Ljava/util/MissingResourceException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 139
    throw p1

    .line 140
    :goto_0
    const-string p1, "korean"

    .line 142
    invoke-virtual {p0, p1, p2, p3}, Lnet/time4j/calendar/service/d;->h(Ljava/lang/String;Ljava/util/Locale;Lnet/time4j/format/x;)[Ljava/lang/String;

    .line 145
    move-result-object p1

    .line 146
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 149
    move-result p2

    .line 150
    if-eqz p2, :cond_8

    .line 152
    const/4 p2, 0x0

    .line 153
    aget-object p1, p1, p2

    .line 155
    goto :goto_1

    .line 156
    :cond_8
    const/4 p2, 0x1

    .line 157
    aget-object p1, p1, p2

    .line 159
    :goto_1
    filled-new-array {p1}, [Ljava/lang/String;

    .line 162
    move-result-object p1

    .line 163
    return-object p1

    .line 164
    :cond_9
    :goto_2
    sget-object p1, Lnet/time4j/calendar/service/d;->a:[Ljava/lang/String;

    .line 166
    return-object p1
.end method

.method public i(Ljava/lang/String;Ljava/util/Locale;Lnet/time4j/format/x;Lnet/time4j/format/m;)[Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    sget-object p1, Lnet/time4j/calendar/service/d;->a:[Ljava/lang/String;

    .line 3
    return-object p1
.end method

.method public k(Ljava/lang/String;)Z
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/service/d;->b:Ljava/util/Set;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public l()[Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/service/d;->b:Ljava/util/Set;

    .line 3
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 6
    move-result v1

    .line 7
    new-array v1, v1, [Ljava/lang/String;

    .line 9
    invoke-interface {v0, v1}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, [Ljava/lang/String;

    .line 15
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "GenericTextProviderSPI"

    .line 3
    return-object v0
.end method
