.class public final Lcoil3/request/s;
.super Ljava/lang/Object;
.source "RequestService.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lcoil3/t;",
        "imageLoader",
        "Lcoil3/util/f0;",
        "systemCallbacks",
        "Lcoil3/util/w;",
        "logger",
        "Lcoil3/request/r;",
        "a",
        "(Lcoil3/t;Lcoil3/util/f0;Lcoil3/util/w;)Lcoil3/request/r;",
        "coil-core_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final a(Lcoil3/t;Lcoil3/util/f0;Lcoil3/util/w;)Lcoil3/request/r;
    .locals 1
    .param p0    # Lcoil3/t;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lcoil3/util/f0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lcoil3/util/w;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcoil3/request/a;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcoil3/request/a;-><init>(Lcoil3/t;Lcoil3/util/f0;Lcoil3/util/w;)V

    .line 6
    return-object v0
.end method
