.class public interface abstract Lcoil3/memory/k;
.super Ljava/lang/Object;
.source "StrongMemoryCache.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\n\n\u0002\u0010\"\n\u0002\u0008\u0004\u0008`\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J;\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0008\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\r\u001a\u00020\u000cH&\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000cH&\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH&\u00a2\u0006\u0004\u0008\u0016\u0010\u0017R\u0014\u0010\r\u001a\u00020\u000c8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u000c8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001a\u0010\u0019R\u001a\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u001c8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001d\u0010\u001e\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006 \u00c0\u0006\u0001"
    }
    d2 = {
        "Lcoil3/memory/k;",
        "",
        "Lcoil3/memory/e$b;",
        "key",
        "Lcoil3/memory/e$c;",
        "c",
        "(Lcoil3/memory/e$b;)Lcoil3/memory/e$c;",
        "Lcoil3/n;",
        "image",
        "",
        "",
        "extras",
        "",
        "size",
        "",
        "d",
        "(Lcoil3/memory/e$b;Lcoil3/n;Ljava/util/Map;J)V",
        "",
        "b",
        "(Lcoil3/memory/e$b;)Z",
        "e",
        "(J)V",
        "clear",
        "()V",
        "m",
        "()J",
        "a",
        "maxSize",
        "",
        "f",
        "()Ljava/util/Set;",
        "keys",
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


# virtual methods
.method public abstract a()J
.end method

.method public abstract b(Lcoil3/memory/e$b;)Z
    .param p1    # Lcoil3/memory/e$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract c(Lcoil3/memory/e$b;)Lcoil3/memory/e$c;
    .param p1    # Lcoil3/memory/e$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation
.end method

.method public abstract clear()V
.end method

.method public abstract d(Lcoil3/memory/e$b;Lcoil3/n;Ljava/util/Map;J)V
    .param p1    # Lcoil3/memory/e$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lcoil3/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/util/Map;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcoil3/memory/e$b;",
            "Lcoil3/n;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;J)V"
        }
    .end annotation
.end method

.method public abstract e(J)V
.end method

.method public abstract f()Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lcoil3/memory/e$b;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract m()J
.end method
