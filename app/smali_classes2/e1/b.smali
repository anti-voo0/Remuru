.class public final synthetic Le1/b;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/Ref$IntRef;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/Ref$IntRef;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Le1/b;->a:Lkotlin/jvm/internal/Ref$IntRef;

    .line 6
    iput p2, p0, Le1/b;->b:I

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Le1/b;->a:Lkotlin/jvm/internal/Ref$IntRef;

    .line 3
    iget v1, p0, Le1/b;->b:I

    .line 5
    invoke-static {v0, v1}, Le1/c;->d(Lkotlin/jvm/internal/Ref$IntRef;I)Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
