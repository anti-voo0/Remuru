.class public final synthetic Lcom/google/common/reflect/h;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/google/common/base/t;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Ljava/util/Map$Entry;

    .line 3
    invoke-static {p1}, Lcom/google/common/reflect/i$a;->T4(Ljava/util/Map$Entry;)Lcom/google/common/reflect/i$a;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
