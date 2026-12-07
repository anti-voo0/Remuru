.class public final synthetic Lorg/jsoup/select/v;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/util/function/Consumer;


# instance fields
.field public final synthetic a:Lorg/jsoup/select/h;


# direct methods
.method public synthetic constructor <init>(Lorg/jsoup/select/h;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lorg/jsoup/select/v;->a:Lorg/jsoup/select/h;

    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/jsoup/select/v;->a:Lorg/jsoup/select/h;

    .line 3
    check-cast p1, Lorg/jsoup/nodes/o;

    .line 5
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 8
    return-void
.end method
