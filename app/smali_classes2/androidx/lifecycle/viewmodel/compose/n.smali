.class final synthetic Landroidx/lifecycle/viewmodel/compose/n;
.super Ljava/lang/Object;
.source "ViewModel.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a>\u0010\u0008\u001a\u00028\u0000\"\n\u0008\u0000\u0010\u0001\u0018\u0001*\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0087\u0008\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001aI\u0010\u000c\u001a\u00028\u0000\"\u0008\u0008\u0000\u0010\u0001*\u00020\u00002\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00028\u00000\n2\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001aS\u0010\u0010\u001a\u00028\u0000\"\u0008\u0008\u0000\u0010\u0001*\u00020\u00002\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00028\u00000\n2\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000eH\u0007\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Landroidx/lifecycle/g2;",
        "VM",
        "Landroidx/lifecycle/o2;",
        "viewModelStoreOwner",
        "",
        "key",
        "Landroidx/lifecycle/k2$c;",
        "factory",
        "a",
        "(Landroidx/lifecycle/o2;Ljava/lang/String;Landroidx/lifecycle/k2$c;Landroidx/compose/runtime/h0;II)Landroidx/lifecycle/g2;",
        "Ljava/lang/Class;",
        "modelClass",
        "b",
        "(Ljava/lang/Class;Landroidx/lifecycle/o2;Ljava/lang/String;Landroidx/lifecycle/k2$c;Landroidx/compose/runtime/h0;II)Landroidx/lifecycle/g2;",
        "Lx2/a;",
        "extras",
        "c",
        "(Ljava/lang/Class;Landroidx/lifecycle/o2;Ljava/lang/String;Landroidx/lifecycle/k2$c;Lx2/a;Landroidx/compose/runtime/h0;II)Landroidx/lifecycle/g2;",
        "lifecycle-viewmodel-compose_release"
    }
    k = 0x5
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
    xs = "androidx/lifecycle/viewmodel/compose/ViewModelKt"
.end annotation


# direct methods
.method public static final a(Landroidx/lifecycle/o2;Ljava/lang/String;Landroidx/lifecycle/k2$c;Landroidx/compose/runtime/h0;II)Landroidx/lifecycle/g2;
    .locals 0
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<VM:",
            "Landroidx/lifecycle/g2;",
            ">(",
            "Landroidx/lifecycle/o2;",
            "Ljava/lang/String;",
            "Landroidx/lifecycle/k2$c;",
            "Landroidx/compose/runtime/h0;",
            "II)TVM;"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Superseded by viewModel that takes CreationExtras"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 p0, p5, 0x1

    .line 3
    if-eqz p0, :cond_1

    .line 5
    sget-object p0, Landroidx/lifecycle/viewmodel/compose/b;->a:Landroidx/lifecycle/viewmodel/compose/b;

    .line 7
    const/4 p1, 0x6

    .line 8
    invoke-virtual {p0, p3, p1}, Landroidx/lifecycle/viewmodel/compose/b;->c(Landroidx/compose/runtime/h0;I)Landroidx/lifecycle/o2;

    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    const-string p1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 19
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    throw p0

    .line 23
    :cond_1
    :goto_0
    invoke-static {}, Lkotlin/jvm/internal/Intrinsics;->P()V

    .line 26
    const/4 p0, 0x0

    .line 27
    throw p0
.end method

.method public static final synthetic b(Ljava/lang/Class;Landroidx/lifecycle/o2;Ljava/lang/String;Landroidx/lifecycle/k2$c;Landroidx/compose/runtime/h0;II)Landroidx/lifecycle/g2;
    .locals 7
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Superseded by viewModel that takes CreationExtras"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p6, 0x2

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object p1, Landroidx/lifecycle/viewmodel/compose/b;->a:Landroidx/lifecycle/viewmodel/compose/b;

    .line 7
    const/4 v0, 0x6

    .line 8
    invoke-virtual {p1, p4, v0}, Landroidx/lifecycle/viewmodel/compose/b;->c(Landroidx/compose/runtime/h0;I)Landroidx/lifecycle/o2;

    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_1

    .line 14
    :cond_0
    move-object v0, p1

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 18
    const-string p1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    throw p0

    .line 24
    :goto_0
    and-int/lit8 p1, p6, 0x4

    .line 26
    const/4 p4, 0x0

    .line 27
    if-eqz p1, :cond_2

    .line 29
    move-object v2, p4

    .line 30
    goto :goto_1

    .line 31
    :cond_2
    move-object v2, p2

    .line 32
    :goto_1
    and-int/lit8 p1, p6, 0x8

    .line 34
    if-eqz p1, :cond_3

    .line 36
    move-object v3, p4

    .line 37
    goto :goto_2

    .line 38
    :cond_3
    move-object v3, p3

    .line 39
    :goto_2
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_4

    .line 45
    const-string p1, "androidx.lifecycle.viewmodel.compose.viewModel (ViewModel.android.kt:80)"

    .line 47
    const p2, -0x4aa73252

    .line 50
    const/4 p3, -0x1

    .line 51
    invoke-static {p2, p5, p3, p1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 54
    :cond_4
    invoke-static {p0}, Lkotlin/jvm/JvmClassMappingKt;->i(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 57
    move-result-object v1

    .line 58
    const/16 v5, 0x8

    .line 60
    const/4 v6, 0x0

    .line 61
    const/4 v4, 0x0

    .line 62
    invoke-static/range {v0 .. v6}, Landroidx/lifecycle/viewmodel/compose/m;->b(Landroidx/lifecycle/o2;Lkotlin/reflect/KClass;Ljava/lang/String;Landroidx/lifecycle/k2$c;Lx2/a;ILjava/lang/Object;)Landroidx/lifecycle/g2;

    .line 65
    move-result-object p0

    .line 66
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 69
    move-result p1

    .line 70
    if-eqz p1, :cond_5

    .line 72
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 75
    :cond_5
    return-object p0
.end method

.method public static final c(Ljava/lang/Class;Landroidx/lifecycle/o2;Ljava/lang/String;Landroidx/lifecycle/k2$c;Lx2/a;Landroidx/compose/runtime/h0;II)Landroidx/lifecycle/g2;
    .locals 1
    .param p0    # Ljava/lang/Class;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/lifecycle/o2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/lifecycle/k2$c;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lx2/a;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<VM:",
            "Landroidx/lifecycle/g2;",
            ">(",
            "Ljava/lang/Class<",
            "TVM;>;",
            "Landroidx/lifecycle/o2;",
            "Ljava/lang/String;",
            "Landroidx/lifecycle/k2$c;",
            "Lx2/a;",
            "Landroidx/compose/runtime/h0;",
            "II)TVM;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p7, 0x2

    .line 3
    if-eqz v0, :cond_1

    .line 5
    sget-object p1, Landroidx/lifecycle/viewmodel/compose/b;->a:Landroidx/lifecycle/viewmodel/compose/b;

    .line 7
    const/4 v0, 0x6

    .line 8
    invoke-virtual {p1, p5, v0}, Landroidx/lifecycle/viewmodel/compose/b;->c(Landroidx/compose/runtime/h0;I)Landroidx/lifecycle/o2;

    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    const-string p1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 19
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    throw p0

    .line 23
    :cond_1
    :goto_0
    and-int/lit8 p5, p7, 0x4

    .line 25
    const/4 v0, 0x0

    .line 26
    if-eqz p5, :cond_2

    .line 28
    move-object p2, v0

    .line 29
    :cond_2
    and-int/lit8 p5, p7, 0x8

    .line 31
    if-eqz p5, :cond_3

    .line 33
    move-object p3, v0

    .line 34
    :cond_3
    and-int/lit8 p5, p7, 0x10

    .line 36
    if-eqz p5, :cond_5

    .line 38
    instance-of p4, p1, Landroidx/lifecycle/a0;

    .line 40
    if-eqz p4, :cond_4

    .line 42
    move-object p4, p1

    .line 43
    check-cast p4, Landroidx/lifecycle/a0;

    .line 45
    invoke-interface {p4}, Landroidx/lifecycle/a0;->getDefaultViewModelCreationExtras()Lx2/a;

    .line 48
    move-result-object p4

    .line 49
    goto :goto_1

    .line 50
    :cond_4
    sget-object p4, Lx2/a$b;->c:Lx2/a$b;

    .line 52
    :cond_5
    :goto_1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 55
    move-result p5

    .line 56
    if-eqz p5, :cond_6

    .line 58
    const-string p5, "androidx.lifecycle.viewmodel.compose.viewModel (ViewModel.android.kt:118)"

    .line 60
    const p7, -0x5d5cbc5a

    .line 63
    const/4 v0, -0x1

    .line 64
    invoke-static {p7, p6, v0, p5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 67
    :cond_6
    invoke-static {p0}, Lkotlin/jvm/JvmClassMappingKt;->i(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 70
    move-result-object p0

    .line 71
    invoke-static {p1, p0, p2, p3, p4}, Landroidx/lifecycle/viewmodel/compose/m;->a(Landroidx/lifecycle/o2;Lkotlin/reflect/KClass;Ljava/lang/String;Landroidx/lifecycle/k2$c;Lx2/a;)Landroidx/lifecycle/g2;

    .line 74
    move-result-object p0

    .line 75
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 78
    move-result p1

    .line 79
    if-eqz p1, :cond_7

    .line 81
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 84
    :cond_7
    return-object p0
.end method
