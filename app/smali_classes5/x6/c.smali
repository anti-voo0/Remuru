.class public final Lx6/c;
.super Ljava/lang/Object;
.source "Firebase.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a\u001d\u0010\u0008\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a#\u0010\u000c\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001a+\u0010\u000e\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u0001H\u0007\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u001a\"\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u0012\"\n\u0008\u0000\u0010\u0011\u0018\u0001*\u00020\u0010H\u0082\u0008\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\"\u0015\u0010\u0018\u001a\u00020\u0003*\u00020\u00008F\u00a2\u0006\u0006\u001a\u0004\u0008\u0016\u0010\u0017\"\u0015\u0010\u000b\u001a\u00020\n*\u00020\u00008F\u00a2\u0006\u0006\u001a\u0004\u0008\u0019\u0010\u001a\u00a8\u0006\u001b"
    }
    d2 = {
        "Lx6/b;",
        "",
        "name",
        "Lcom/google/firebase/g;",
        "a",
        "(Lx6/b;Ljava/lang/String;)Lcom/google/firebase/g;",
        "Landroid/content/Context;",
        "context",
        "e",
        "(Lx6/b;Landroid/content/Context;)Lcom/google/firebase/g;",
        "Lcom/google/firebase/p;",
        "options",
        "f",
        "(Lx6/b;Landroid/content/Context;Lcom/google/firebase/p;)Lcom/google/firebase/g;",
        "g",
        "(Lx6/b;Landroid/content/Context;Lcom/google/firebase/p;Ljava/lang/String;)Lcom/google/firebase/g;",
        "",
        "T",
        "Lcom/google/firebase/components/c;",
        "Lkotlinx/coroutines/m0;",
        "b",
        "()Lcom/google/firebase/components/c;",
        "c",
        "(Lx6/b;)Lcom/google/firebase/g;",
        "app",
        "d",
        "(Lx6/b;)Lcom/google/firebase/p;",
        "com.google.firebase-firebase-common"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final a(Lx6/b;Ljava/lang/String;)Lcom/google/firebase/g;
    .locals 1
    .param p0    # Lx6/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string p0, "name"

    .line 8
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-static {p1}, Lcom/google/firebase/g;->q(Ljava/lang/String;)Lcom/google/firebase/g;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method private static final b()Lcom/google/firebase/components/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Ljava/lang/annotation/Annotation;",
            ">()",
            "Lcom/google/firebase/components/c<",
            "Lkotlinx/coroutines/m0;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lkotlin/jvm/internal/Intrinsics;->P()V

    .line 4
    const/4 v0, 0x0

    .line 5
    throw v0
.end method

.method public static final c(Lx6/b;)Lcom/google/firebase/g;
    .locals 1
    .param p0    # Lx6/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-static {}, Lcom/google/firebase/g;->p()Lcom/google/firebase/g;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final d(Lx6/b;)Lcom/google/firebase/p;
    .locals 1
    .param p0    # Lx6/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object p0, Lx6/b;->a:Lx6/b;

    .line 8
    invoke-static {p0}, Lx6/c;->c(Lx6/b;)Lcom/google/firebase/g;

    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, Lcom/google/firebase/g;->s()Lcom/google/firebase/p;

    .line 15
    move-result-object p0

    .line 16
    const-string v0, "Firebase.app.options"

    .line 18
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    return-object p0
.end method

.method public static final e(Lx6/b;Landroid/content/Context;)Lcom/google/firebase/g;
    .locals 1
    .param p0    # Lx6/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/Deprecated;
        message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration."
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = ""
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string p0, "context"

    .line 8
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-static {p1}, Lcom/google/firebase/g;->x(Landroid/content/Context;)Lcom/google/firebase/g;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static final f(Lx6/b;Landroid/content/Context;Lcom/google/firebase/p;)Lcom/google/firebase/g;
    .locals 1
    .param p0    # Lx6/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lcom/google/firebase/p;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/Deprecated;
        message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration."
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = ""
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string p0, "context"

    .line 8
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string p0, "options"

    .line 13
    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    invoke-static {p1, p2}, Lcom/google/firebase/g;->y(Landroid/content/Context;Lcom/google/firebase/p;)Lcom/google/firebase/g;

    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public static final g(Lx6/b;Landroid/content/Context;Lcom/google/firebase/p;Ljava/lang/String;)Lcom/google/firebase/g;
    .locals 1
    .param p0    # Lx6/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lcom/google/firebase/p;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/Deprecated;
        message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration."
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = ""
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string p0, "context"

    .line 8
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string p0, "options"

    .line 13
    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string p0, "name"

    .line 18
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    invoke-static {p1, p2, p3}, Lcom/google/firebase/g;->z(Landroid/content/Context;Lcom/google/firebase/p;Ljava/lang/String;)Lcom/google/firebase/g;

    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method
