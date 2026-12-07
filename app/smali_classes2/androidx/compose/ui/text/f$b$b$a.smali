.class public final Landroidx/compose/ui/text/f$b$b$a;
.super Ljava/lang/Object;
.source "AnnotatedString.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/ui/text/f$b$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\'\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u0007\"\u0004\u0008\u0001\u0010\u00042\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u0005\u00a2\u0006\u0004\u0008\u0008\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "Landroidx/compose/ui/text/f$b$b$a;",
        "",
        "<init>",
        "()V",
        "T",
        "Landroidx/compose/ui/text/f$e;",
        "range",
        "Landroidx/compose/ui/text/f$b$b;",
        "a",
        "(Landroidx/compose/ui/text/f$e;)Landroidx/compose/ui/text/f$b$b;",
        "ui-text"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/text/f$e;)Landroidx/compose/ui/text/f$b$b;
    .locals 4
    .param p1    # Landroidx/compose/ui/text/f$e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/ui/text/f$e<",
            "TT;>;)",
            "Landroidx/compose/ui/text/f$b$b<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/f$b$b;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/ui/text/f$e;->h()Ljava/lang/Object;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p1}, Landroidx/compose/ui/text/f$e;->i()I

    .line 10
    move-result v2

    .line 11
    invoke-virtual {p1}, Landroidx/compose/ui/text/f$e;->g()I

    .line 14
    move-result v3

    .line 15
    invoke-virtual {p1}, Landroidx/compose/ui/text/f$e;->j()Ljava/lang/String;

    .line 18
    move-result-object p1

    .line 19
    invoke-direct {v0, v1, v2, v3, p1}, Landroidx/compose/ui/text/f$b$b;-><init>(Ljava/lang/Object;IILjava/lang/String;)V

    .line 22
    return-object v0
.end method
