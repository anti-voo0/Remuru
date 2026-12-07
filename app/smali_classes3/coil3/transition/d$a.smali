.class public interface abstract Lcoil3/transition/d$a;
.super Ljava/lang/Object;
.source "Transition.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcoil3/transition/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcoil3/transition/d$a$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00e6\u0080\u0001\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006\t\u00c0\u0006\u0001"
    }
    d2 = {
        "Lcoil3/transition/d$a;",
        "",
        "Lcoil3/transition/e;",
        "target",
        "Lcoil3/request/l;",
        "result",
        "Lcoil3/transition/d;",
        "a",
        "(Lcoil3/transition/e;Lcoil3/request/l;)Lcoil3/transition/d;",
        "coil-core_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final a:Lcoil3/transition/d$a$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final b:Lcoil3/transition/d$a;
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcoil3/transition/d$a$a;->a:Lcoil3/transition/d$a$a;

    .line 3
    sput-object v0, Lcoil3/transition/d$a;->a:Lcoil3/transition/d$a$a;

    .line 5
    new-instance v0, Lcoil3/transition/c$a;

    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 10
    sput-object v0, Lcoil3/transition/d$a;->b:Lcoil3/transition/d$a;

    .line 12
    return-void
.end method


# virtual methods
.method public abstract a(Lcoil3/transition/e;Lcoil3/request/l;)Lcoil3/transition/d;
    .param p1    # Lcoil3/transition/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lcoil3/request/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation
.end method
