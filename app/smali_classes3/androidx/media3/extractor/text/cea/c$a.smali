.class final Landroidx/media3/extractor/text/cea/c$a;
.super Ljava/lang/Object;
.source "Cea708Decoder.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/extractor/text/cea/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# static fields
.field private static final c:Ljava/util/Comparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Comparator<",
            "Landroidx/media3/extractor/text/cea/c$a;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Landroidx/media3/common/text/a;

.field public final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/extractor/text/cea/b;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/media3/extractor/text/cea/c$a;->c:Ljava/util/Comparator;

    .line 8
    return-void
.end method

.method public constructor <init>(Ljava/lang/CharSequence;Landroid/text/Layout$Alignment;FIIFIFZII)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/media3/common/text/a$c;

    .line 6
    invoke-direct {v0}, Landroidx/media3/common/text/a$c;-><init>()V

    .line 9
    invoke-virtual {v0, p1}, Landroidx/media3/common/text/a$c;->B(Ljava/lang/CharSequence;)Landroidx/media3/common/text/a$c;

    .line 12
    invoke-virtual {v0, p2}, Landroidx/media3/common/text/a$c;->C(Landroid/text/Layout$Alignment;)Landroidx/media3/common/text/a$c;

    .line 15
    invoke-virtual {v0, p3, p4}, Landroidx/media3/common/text/a$c;->u(FI)Landroidx/media3/common/text/a$c;

    .line 18
    invoke-virtual {v0, p5}, Landroidx/media3/common/text/a$c;->v(I)Landroidx/media3/common/text/a$c;

    .line 21
    invoke-virtual {v0, p6}, Landroidx/media3/common/text/a$c;->x(F)Landroidx/media3/common/text/a$c;

    .line 24
    invoke-virtual {v0, p7}, Landroidx/media3/common/text/a$c;->y(I)Landroidx/media3/common/text/a$c;

    .line 27
    invoke-virtual {v0, p8}, Landroidx/media3/common/text/a$c;->A(F)Landroidx/media3/common/text/a$c;

    .line 30
    if-eqz p9, :cond_0

    .line 32
    invoke-virtual {v0, p10}, Landroidx/media3/common/text/a$c;->F(I)Landroidx/media3/common/text/a$c;

    .line 35
    :cond_0
    invoke-virtual {v0}, Landroidx/media3/common/text/a$c;->a()Landroidx/media3/common/text/a;

    .line 38
    move-result-object p1

    .line 39
    iput-object p1, p0, Landroidx/media3/extractor/text/cea/c$a;->a:Landroidx/media3/common/text/a;

    .line 41
    iput p11, p0, Landroidx/media3/extractor/text/cea/c$a;->b:I

    .line 43
    return-void
.end method

.method public static synthetic a(Landroidx/media3/extractor/text/cea/c$a;Landroidx/media3/extractor/text/cea/c$a;)I
    .locals 0

    .prologue
    .line 1
    iget p1, p1, Landroidx/media3/extractor/text/cea/c$a;->b:I

    .line 3
    iget p0, p0, Landroidx/media3/extractor/text/cea/c$a;->b:I

    .line 5
    invoke-static {p1, p0}, Ljava/lang/Integer;->compare(II)I

    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method static synthetic b()Ljava/util/Comparator;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/extractor/text/cea/c$a;->c:Ljava/util/Comparator;

    .line 3
    return-object v0
.end method
