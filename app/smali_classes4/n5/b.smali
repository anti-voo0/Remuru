.class public final enum Ln5/b;
.super Ljava/lang/Enum;
.source "SurfaceColors.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Ln5/b;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Ln5/b;

.field public static final enum SURFACE_0:Ln5/b;

.field public static final enum SURFACE_1:Ln5/b;

.field public static final enum SURFACE_2:Ln5/b;

.field public static final enum SURFACE_3:Ln5/b;

.field public static final enum SURFACE_4:Ln5/b;

.field public static final enum SURFACE_5:Ln5/b;


# instance fields
.field private final elevationResId:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Ln5/b;

    .line 3
    const/4 v1, 0x0

    .line 4
    sget v2, Lk5/a$f;->Kb:I

    .line 6
    const-string v3, "SURFACE_0"

    .line 8
    invoke-direct {v0, v3, v1, v2}, Ln5/b;-><init>(Ljava/lang/String;II)V

    .line 11
    sput-object v0, Ln5/b;->SURFACE_0:Ln5/b;

    .line 13
    new-instance v0, Ln5/b;

    .line 15
    const/4 v1, 0x1

    .line 16
    sget v2, Lk5/a$f;->Lb:I

    .line 18
    const-string v3, "SURFACE_1"

    .line 20
    invoke-direct {v0, v3, v1, v2}, Ln5/b;-><init>(Ljava/lang/String;II)V

    .line 23
    sput-object v0, Ln5/b;->SURFACE_1:Ln5/b;

    .line 25
    new-instance v0, Ln5/b;

    .line 27
    const/4 v1, 0x2

    .line 28
    sget v2, Lk5/a$f;->Mb:I

    .line 30
    const-string v3, "SURFACE_2"

    .line 32
    invoke-direct {v0, v3, v1, v2}, Ln5/b;-><init>(Ljava/lang/String;II)V

    .line 35
    sput-object v0, Ln5/b;->SURFACE_2:Ln5/b;

    .line 37
    new-instance v0, Ln5/b;

    .line 39
    const/4 v1, 0x3

    .line 40
    sget v2, Lk5/a$f;->Nb:I

    .line 42
    const-string v3, "SURFACE_3"

    .line 44
    invoke-direct {v0, v3, v1, v2}, Ln5/b;-><init>(Ljava/lang/String;II)V

    .line 47
    sput-object v0, Ln5/b;->SURFACE_3:Ln5/b;

    .line 49
    new-instance v0, Ln5/b;

    .line 51
    const/4 v1, 0x4

    .line 52
    sget v2, Lk5/a$f;->Ob:I

    .line 54
    const-string v3, "SURFACE_4"

    .line 56
    invoke-direct {v0, v3, v1, v2}, Ln5/b;-><init>(Ljava/lang/String;II)V

    .line 59
    sput-object v0, Ln5/b;->SURFACE_4:Ln5/b;

    .line 61
    new-instance v0, Ln5/b;

    .line 63
    const/4 v1, 0x5

    .line 64
    sget v2, Lk5/a$f;->Pb:I

    .line 66
    const-string v3, "SURFACE_5"

    .line 68
    invoke-direct {v0, v3, v1, v2}, Ln5/b;-><init>(Ljava/lang/String;II)V

    .line 71
    sput-object v0, Ln5/b;->SURFACE_5:Ln5/b;

    .line 73
    invoke-static {}, Ln5/b;->a()[Ln5/b;

    .line 76
    move-result-object v0

    .line 77
    sput-object v0, Ln5/b;->$VALUES:[Ln5/b;

    .line 79
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000,
            0x0
        }
        names = {
            null,
            null,
            null
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    iput p3, p0, Ln5/b;->elevationResId:I

    .line 6
    return-void
.end method

.method private static synthetic a()[Ln5/b;
    .locals 6

    .prologue
    .line 1
    sget-object v0, Ln5/b;->SURFACE_0:Ln5/b;

    .line 3
    sget-object v1, Ln5/b;->SURFACE_1:Ln5/b;

    .line 5
    sget-object v2, Ln5/b;->SURFACE_2:Ln5/b;

    .line 7
    sget-object v3, Ln5/b;->SURFACE_3:Ln5/b;

    .line 9
    sget-object v4, Ln5/b;->SURFACE_4:Ln5/b;

    .line 11
    sget-object v5, Ln5/b;->SURFACE_5:Ln5/b;

    .line 13
    filled-new-array/range {v0 .. v5}, [Ln5/b;

    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public static c(Landroid/content/Context;F)I
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # F
        .annotation build Landroidx/annotation/r;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ln5/a;

    .line 3
    invoke-direct {v0, p0}, Ln5/a;-><init>(Landroid/content/Context;)V

    .line 6
    sget v1, Lk5/a$c;->s2:I

    .line 8
    invoke-static {p0, v1}, Lcom/google/android/material/color/u;->f(Landroid/content/Context;I)Ljava/lang/Integer;

    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_0

    .line 14
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 17
    move-result p0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    :goto_0
    invoke-virtual {v0, p0, p1}, Ln5/a;->c(IF)I

    .line 23
    move-result p0

    .line 24
    return p0
.end method

.method public static valueOf(Ljava/lang/String;)Ln5/b;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Ln5/b;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ln5/b;

    .line 9
    return-object p0
.end method

.method public static values()[Ln5/b;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Ln5/b;->$VALUES:[Ln5/b;

    .line 3
    invoke-virtual {v0}, [Ln5/b;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ln5/b;

    .line 9
    return-object v0
.end method


# virtual methods
.method public b(Landroid/content/Context;)I
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Ln5/b;->elevationResId:I

    .line 7
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimension(I)F

    .line 10
    move-result v0

    .line 11
    invoke-static {p1, v0}, Ln5/b;->c(Landroid/content/Context;F)I

    .line 14
    move-result p1

    .line 15
    return p1
.end method
