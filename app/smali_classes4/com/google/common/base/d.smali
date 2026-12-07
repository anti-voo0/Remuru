.class public abstract enum Lcom/google/common/base/d;
.super Ljava/lang/Enum;
.source "CaseFormat.java"


# annotations
.annotation build Lcom/google/common/annotations/b;
.end annotation

.annotation runtime Lcom/google/common/base/k;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/common/base/d$f;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/google/common/base/d;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/google/common/base/d;

.field public static final enum LOWER_CAMEL:Lcom/google/common/base/d;

.field public static final enum LOWER_HYPHEN:Lcom/google/common/base/d;

.field public static final enum LOWER_UNDERSCORE:Lcom/google/common/base/d;

.field public static final enum UPPER_CAMEL:Lcom/google/common/base/d;

.field public static final enum UPPER_UNDERSCORE:Lcom/google/common/base/d;


# instance fields
.field private final wordBoundary:Lcom/google/common/base/e;

.field private final wordSeparator:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 15

    .prologue
    .line 1
    new-instance v0, Lcom/google/common/base/d$a;

    .line 3
    new-instance v3, Lcom/google/common/base/e$m;

    .line 5
    const/16 v1, 0x2d

    .line 7
    invoke-direct {v3, v1}, Lcom/google/common/base/e$m;-><init>(C)V

    .line 10
    const/4 v5, 0x0

    .line 11
    const-string v1, "LOWER_HYPHEN"

    .line 13
    const/4 v2, 0x0

    .line 14
    const-string v4, "-"

    .line 16
    invoke-direct/range {v0 .. v5}, Lcom/google/common/base/d;-><init>(Ljava/lang/String;ILcom/google/common/base/e;Ljava/lang/String;Lcom/google/common/base/d$a;)V

    .line 19
    sput-object v0, Lcom/google/common/base/d;->LOWER_HYPHEN:Lcom/google/common/base/d;

    .line 21
    new-instance v1, Lcom/google/common/base/d$b;

    .line 23
    new-instance v4, Lcom/google/common/base/e$m;

    .line 25
    const/16 v0, 0x5f

    .line 27
    invoke-direct {v4, v0}, Lcom/google/common/base/e$m;-><init>(C)V

    .line 30
    const/4 v6, 0x0

    .line 31
    const-string v2, "LOWER_UNDERSCORE"

    .line 33
    const/4 v3, 0x1

    .line 34
    const-string v5, "_"

    .line 36
    invoke-direct/range {v1 .. v6}, Lcom/google/common/base/d;-><init>(Ljava/lang/String;ILcom/google/common/base/e;Ljava/lang/String;Lcom/google/common/base/d$a;)V

    .line 39
    sput-object v1, Lcom/google/common/base/d;->LOWER_UNDERSCORE:Lcom/google/common/base/d;

    .line 41
    new-instance v2, Lcom/google/common/base/d$c;

    .line 43
    new-instance v5, Lcom/google/common/base/e$k;

    .line 45
    const/16 v1, 0x41

    .line 47
    const/16 v8, 0x5a

    .line 49
    invoke-direct {v5, v1, v8}, Lcom/google/common/base/e$k;-><init>(CC)V

    .line 52
    const/4 v7, 0x0

    .line 53
    const-string v3, "LOWER_CAMEL"

    .line 55
    const/4 v4, 0x2

    .line 56
    const-string v6, ""

    .line 58
    invoke-direct/range {v2 .. v7}, Lcom/google/common/base/d;-><init>(Ljava/lang/String;ILcom/google/common/base/e;Ljava/lang/String;Lcom/google/common/base/d$a;)V

    .line 61
    sput-object v2, Lcom/google/common/base/d;->LOWER_CAMEL:Lcom/google/common/base/d;

    .line 63
    new-instance v9, Lcom/google/common/base/d$d;

    .line 65
    new-instance v12, Lcom/google/common/base/e$k;

    .line 67
    invoke-direct {v12, v1, v8}, Lcom/google/common/base/e$k;-><init>(CC)V

    .line 70
    const/4 v14, 0x0

    .line 71
    const-string v10, "UPPER_CAMEL"

    .line 73
    const/4 v11, 0x3

    .line 74
    const-string v13, ""

    .line 76
    invoke-direct/range {v9 .. v14}, Lcom/google/common/base/d;-><init>(Ljava/lang/String;ILcom/google/common/base/e;Ljava/lang/String;Lcom/google/common/base/d$a;)V

    .line 79
    sput-object v9, Lcom/google/common/base/d;->UPPER_CAMEL:Lcom/google/common/base/d;

    .line 81
    new-instance v1, Lcom/google/common/base/d$e;

    .line 83
    new-instance v4, Lcom/google/common/base/e$m;

    .line 85
    invoke-direct {v4, v0}, Lcom/google/common/base/e$m;-><init>(C)V

    .line 88
    const/4 v6, 0x0

    .line 89
    const-string v2, "UPPER_UNDERSCORE"

    .line 91
    const/4 v3, 0x4

    .line 92
    const-string v5, "_"

    .line 94
    invoke-direct/range {v1 .. v6}, Lcom/google/common/base/d;-><init>(Ljava/lang/String;ILcom/google/common/base/e;Ljava/lang/String;Lcom/google/common/base/d$a;)V

    .line 97
    sput-object v1, Lcom/google/common/base/d;->UPPER_UNDERSCORE:Lcom/google/common/base/d;

    .line 99
    invoke-static {}, Lcom/google/common/base/d;->a()[Lcom/google/common/base/d;

    .line 102
    move-result-object v0

    .line 103
    sput-object v0, Lcom/google/common/base/d;->$VALUES:[Lcom/google/common/base/d;

    .line 105
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILcom/google/common/base/e;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000,
            0x0,
            0x0
        }
        names = {
            "$enum$name",
            "$enum$ordinal",
            "wordBoundary",
            "wordSeparator"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/base/e;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 3
    iput-object p3, p0, Lcom/google/common/base/d;->wordBoundary:Lcom/google/common/base/e;

    .line 4
    iput-object p4, p0, Lcom/google/common/base/d;->wordSeparator:Ljava/lang/String;

    return-void
.end method

.method synthetic constructor <init>(Ljava/lang/String;ILcom/google/common/base/e;Ljava/lang/String;Lcom/google/common/base/d$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/google/common/base/d;-><init>(Ljava/lang/String;ILcom/google/common/base/e;Ljava/lang/String;)V

    return-void
.end method

.method private static synthetic a()[Lcom/google/common/base/d;
    .locals 5

    .prologue
    .line 1
    sget-object v0, Lcom/google/common/base/d;->LOWER_HYPHEN:Lcom/google/common/base/d;

    .line 3
    sget-object v1, Lcom/google/common/base/d;->LOWER_UNDERSCORE:Lcom/google/common/base/d;

    .line 5
    sget-object v2, Lcom/google/common/base/d;->LOWER_CAMEL:Lcom/google/common/base/d;

    .line 7
    sget-object v3, Lcom/google/common/base/d;->UPPER_CAMEL:Lcom/google/common/base/d;

    .line 9
    sget-object v4, Lcom/google/common/base/d;->UPPER_UNDERSCORE:Lcom/google/common/base/d;

    .line 11
    filled-new-array {v0, v1, v2, v3, v4}, [Lcom/google/common/base/d;

    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method static synthetic b(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/common/base/d;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static e(Ljava/lang/String;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "word"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    .line 17
    move-result v1

    .line 18
    invoke-static {v1}, Lcom/google/common/base/c;->h(C)C

    .line 21
    move-result v1

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 25
    const/4 v1, 0x1

    .line 26
    invoke-virtual {p0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 29
    move-result-object p0

    .line 30
    invoke-static {p0}, Lcom/google/common/base/c;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/google/common/base/d;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8000
        }
        names = {
            "name"
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Lcom/google/common/base/d;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/common/base/d;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/google/common/base/d;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/common/base/d;->$VALUES:[Lcom/google/common/base/d;

    .line 3
    invoke-virtual {v0}, [Lcom/google/common/base/d;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/google/common/base/d;

    .line 9
    return-object v0
.end method


# virtual methods
.method c(Lcom/google/common/base/d;Ljava/lang/String;)Ljava/lang/String;
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "format",
            "s"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, -0x1

    .line 4
    move v3, v2

    .line 5
    :goto_0
    iget-object v4, p0, Lcom/google/common/base/d;->wordBoundary:Lcom/google/common/base/e;

    .line 7
    add-int/lit8 v3, v3, 0x1

    .line 9
    invoke-virtual {v4, p2, v3}, Lcom/google/common/base/e;->o(Ljava/lang/CharSequence;I)I

    .line 12
    move-result v3

    .line 13
    if-eq v3, v2, :cond_1

    .line 15
    if-nez v1, :cond_0

    .line 17
    new-instance v0, Ljava/lang/StringBuilder;

    .line 19
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 22
    move-result v4

    .line 23
    iget-object v5, p1, Lcom/google/common/base/d;->wordSeparator:Ljava/lang/String;

    .line 25
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 28
    move-result v5

    .line 29
    mul-int/lit8 v5, v5, 0x4

    .line 31
    add-int/2addr v5, v4

    .line 32
    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 35
    invoke-virtual {p2, v1, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {p1, v1}, Lcom/google/common/base/d;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    goto :goto_1

    .line 47
    :cond_0
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    invoke-virtual {p2, v1, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {p1, v1}, Lcom/google/common/base/d;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    :goto_1
    iget-object v1, p1, Lcom/google/common/base/d;->wordSeparator:Ljava/lang/String;

    .line 63
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    iget-object v1, p0, Lcom/google/common/base/d;->wordSeparator:Ljava/lang/String;

    .line 68
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 71
    move-result v1

    .line 72
    add-int/2addr v1, v3

    .line 73
    goto :goto_0

    .line 74
    :cond_1
    if-nez v1, :cond_2

    .line 76
    invoke-virtual {p1, p2}, Lcom/google/common/base/d;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 79
    move-result-object p1

    .line 80
    return-object p1

    .line 81
    :cond_2
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    invoke-virtual {p2, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 87
    move-result-object p2

    .line 88
    invoke-virtual {p1, p2}, Lcom/google/common/base/d;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 91
    move-result-object p1

    .line 92
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    move-result-object p1

    .line 99
    return-object p1
.end method

.method public d(Lcom/google/common/base/d;)Lcom/google/common/base/i;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "targetFormat"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/base/d;",
            ")",
            "Lcom/google/common/base/i<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/common/base/d$f;

    .line 3
    invoke-direct {v0, p0, p1}, Lcom/google/common/base/d$f;-><init>(Lcom/google/common/base/d;Lcom/google/common/base/d;)V

    .line 6
    return-object v0
.end method

.method f(Ljava/lang/String;)Ljava/lang/String;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "word"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/google/common/base/d;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method abstract g(Ljava/lang/String;)Ljava/lang/String;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "word"
        }
    .end annotation
.end method

.method public final h(Lcom/google/common/base/d;Ljava/lang/String;)Ljava/lang/String;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "format",
            "str"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    if-ne p1, p0, :cond_0

    .line 9
    return-object p2

    .line 10
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/google/common/base/d;->c(Lcom/google/common/base/d;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method
