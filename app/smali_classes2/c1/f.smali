.class public final synthetic Lc1/f;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lc1/g;


# direct methods
.method public synthetic constructor <init>(Lc1/g;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lc1/f;->a:Lc1/g;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lc1/f;->a:Lc1/g;

    .line 3
    invoke-static {v0}, Lc1/g;->a(Lc1/g;)Landroid/graphics/Shader;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
