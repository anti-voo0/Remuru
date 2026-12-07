.class public final synthetic Lcom/google/common/cache/n;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/google/common/base/t;


# instance fields
.field public final synthetic a:Lcom/google/common/cache/m$m;


# direct methods
.method public synthetic constructor <init>(Lcom/google/common/cache/m$m;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/common/cache/n;->a:Lcom/google/common/cache/m$m;

    .line 6
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/cache/n;->a:Lcom/google/common/cache/m$m;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/common/cache/m$m;->l(Ljava/lang/Object;)Z

    .line 6
    return-object p1
.end method
