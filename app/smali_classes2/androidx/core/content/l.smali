.class public Landroidx/core/content/l;
.super Ljava/lang/Object;
.source "IntentSanitizer.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/content/l$b;,
        Landroidx/core/content/l$c;,
        Landroidx/core/content/l$d;
    }
.end annotation


# static fields
.field private static final p:Ljava/lang/String;


# instance fields
.field private a:I

.field private b:Landroidx/core/util/z;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/core/util/z<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private c:Landroidx/core/util/z;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/core/util/z<",
            "Landroid/net/Uri;",
            ">;"
        }
    .end annotation
.end field

.field private d:Landroidx/core/util/z;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/core/util/z<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private e:Landroidx/core/util/z;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/core/util/z<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private f:Landroidx/core/util/z;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/core/util/z<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private g:Landroidx/core/util/z;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/core/util/z<",
            "Landroid/content/ComponentName;",
            ">;"
        }
    .end annotation
.end field

.field private h:Z

.field private i:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/core/util/z<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field

.field private j:Z

.field private k:Landroidx/core/util/z;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/core/util/z<",
            "Landroid/net/Uri;",
            ">;"
        }
    .end annotation
.end field

.field private l:Landroidx/core/util/z;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/core/util/z<",
            "Landroid/content/ClipData;",
            ">;"
        }
    .end annotation
.end field

.field private m:Z

.field private n:Z

.field private o:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "IntentSanitizer"

    sput-object v0, Landroidx/core/content/l;->p:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method constructor <init>(Landroidx/core/content/l$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic a(Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ljava/lang/SecurityException;

    .line 3
    invoke-direct {v0, p0}, Ljava/lang/SecurityException;-><init>(Ljava/lang/String;)V

    .line 6
    throw v0
.end method

.method public static synthetic b(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method static synthetic c(Landroidx/core/content/l;Z)Z
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/core/content/l;->j:Z

    .line 3
    return p1
.end method

.method static synthetic d(Landroidx/core/content/l;I)I
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/core/content/l;->a:I

    .line 3
    return p1
.end method

.method static synthetic e(Landroidx/core/content/l;Landroidx/core/util/z;)Landroidx/core/util/z;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/content/l;->k:Landroidx/core/util/z;

    .line 3
    return-object p1
.end method

.method static synthetic f(Landroidx/core/content/l;Landroidx/core/util/z;)Landroidx/core/util/z;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/content/l;->l:Landroidx/core/util/z;

    .line 3
    return-object p1
.end method

.method static synthetic g(Landroidx/core/content/l;Z)Z
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/core/content/l;->m:Z

    .line 3
    return p1
.end method

.method static synthetic h(Landroidx/core/content/l;Z)Z
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/core/content/l;->n:Z

    .line 3
    return p1
.end method

.method static synthetic i(Landroidx/core/content/l;Z)Z
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/core/content/l;->o:Z

    .line 3
    return p1
.end method

.method static synthetic j(Landroidx/core/content/l;Landroidx/core/util/z;)Landroidx/core/util/z;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/content/l;->b:Landroidx/core/util/z;

    .line 3
    return-object p1
.end method

.method static synthetic k(Landroidx/core/content/l;Landroidx/core/util/z;)Landroidx/core/util/z;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/content/l;->c:Landroidx/core/util/z;

    .line 3
    return-object p1
.end method

.method static synthetic l(Landroidx/core/content/l;Landroidx/core/util/z;)Landroidx/core/util/z;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/content/l;->d:Landroidx/core/util/z;

    .line 3
    return-object p1
.end method

.method static synthetic m(Landroidx/core/content/l;Landroidx/core/util/z;)Landroidx/core/util/z;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/content/l;->e:Landroidx/core/util/z;

    .line 3
    return-object p1
.end method

.method static synthetic n(Landroidx/core/content/l;Landroidx/core/util/z;)Landroidx/core/util/z;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/content/l;->f:Landroidx/core/util/z;

    .line 3
    return-object p1
.end method

.method static synthetic o(Landroidx/core/content/l;Z)Z
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/core/content/l;->h:Z

    .line 3
    return p1
.end method

.method static synthetic p(Landroidx/core/content/l;Landroidx/core/util/z;)Landroidx/core/util/z;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/content/l;->g:Landroidx/core/util/z;

    .line 3
    return-object p1
.end method

.method static synthetic q(Landroidx/core/content/l;Ljava/util/Map;)Ljava/util/Map;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/content/l;->i:Ljava/util/Map;

    .line 3
    return-object p1
.end method

.method private static r(ILandroid/content/ClipData$Item;Landroidx/core/util/e;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroid/content/ClipData$Item;",
            "Landroidx/core/util/e<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/content/ClipData$Item;->getHtmlText()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    invoke-virtual {p1}, Landroid/content/ClipData$Item;->getIntent()Landroid/content/Intent;

    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-void

    .line 15
    :cond_1
    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 17
    const-string v1, "ClipData item at position "

    .line 19
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 25
    const-string p0, " contains htmlText, textLinks or intent: "

    .line 27
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    move-result-object p0

    .line 37
    invoke-interface {p2, p0}, Landroidx/core/util/e;->accept(Ljava/lang/Object;)V

    .line 40
    return-void
.end method

.method private static synthetic s(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private t(Landroid/content/Intent;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    if-nez p3, :cond_0

    .line 3
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 6
    move-result-object p1

    .line 7
    const/4 p3, 0x0

    .line 8
    invoke-virtual {p1, p2, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    return-void

    .line 12
    :cond_0
    instance-of v0, p3, Landroid/os/Parcelable;

    .line 14
    if-eqz v0, :cond_1

    .line 16
    check-cast p3, Landroid/os/Parcelable;

    .line 18
    invoke-virtual {p1, p2, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 21
    return-void

    .line 22
    :cond_1
    instance-of v0, p3, [Landroid/os/Parcelable;

    .line 24
    if-eqz v0, :cond_2

    .line 26
    check-cast p3, [Landroid/os/Parcelable;

    .line 28
    invoke-virtual {p1, p2, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 31
    return-void

    .line 32
    :cond_2
    instance-of v0, p3, Ljava/io/Serializable;

    .line 34
    if-eqz v0, :cond_3

    .line 36
    check-cast p3, Ljava/io/Serializable;

    .line 38
    invoke-virtual {p1, p2, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    .line 41
    return-void

    .line 42
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 44
    new-instance p2, Ljava/lang/StringBuilder;

    .line 46
    const-string v0, "Unsupported type "

    .line 48
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 51
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    move-result-object p3

    .line 55
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 58
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    move-result-object p2

    .line 62
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 65
    throw p1
.end method

.method static x(Landroid/content/Intent;Landroid/content/Intent;Landroidx/core/util/z;ZLandroidx/core/util/z;Landroidx/core/util/e;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Intent;",
            "Landroid/content/Intent;",
            "Landroidx/core/util/z<",
            "Landroid/content/ClipData;",
            ">;Z",
            "Landroidx/core/util/z<",
            "Landroid/net/Uri;",
            ">;",
            "Landroidx/core/util/e<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/content/Intent;->getClipData()Landroid/content/ClipData;

    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 7
    goto/16 :goto_7

    .line 9
    :cond_0
    if-eqz p2, :cond_1

    .line 11
    invoke-interface {p2, p0}, Landroidx/core/util/z;->test(Ljava/lang/Object;)Z

    .line 14
    move-result p2

    .line 15
    if-eqz p2, :cond_1

    .line 17
    invoke-virtual {p1, p0}, Landroid/content/Intent;->setClipData(Landroid/content/ClipData;)V

    .line 20
    return-void

    .line 21
    :cond_1
    const/4 p2, 0x0

    .line 22
    const/4 v0, 0x0

    .line 23
    move-object v1, p2

    .line 24
    :goto_0
    invoke-virtual {p0}, Landroid/content/ClipData;->getItemCount()I

    .line 27
    move-result v2

    .line 28
    if-ge v0, v2, :cond_c

    .line 30
    invoke-virtual {p0, v0}, Landroid/content/ClipData;->getItemAt(I)Landroid/content/ClipData$Item;

    .line 33
    move-result-object v2

    .line 34
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 36
    const/16 v4, 0x1f

    .line 38
    if-lt v3, v4, :cond_2

    .line 40
    invoke-static {v0, v2, p5}, Landroidx/core/content/l$c;->a(ILandroid/content/ClipData$Item;Landroidx/core/util/e;)V

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    invoke-static {v0, v2, p5}, Landroidx/core/content/l;->r(ILandroid/content/ClipData$Item;Landroidx/core/util/e;)V

    .line 47
    :goto_1
    if-eqz p3, :cond_3

    .line 49
    invoke-virtual {v2}, Landroid/content/ClipData$Item;->getText()Ljava/lang/CharSequence;

    .line 52
    move-result-object v3

    .line 53
    goto :goto_2

    .line 54
    :cond_3
    invoke-virtual {v2}, Landroid/content/ClipData$Item;->getText()Ljava/lang/CharSequence;

    .line 57
    move-result-object v3

    .line 58
    if-eqz v3, :cond_4

    .line 60
    const-string v3, "Item text cannot contain value. Item position: "

    .line 62
    const-string v4, ". Text: "

    .line 64
    invoke-static {v3, v0, v4}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    move-result-object v3

    .line 68
    invoke-virtual {v2}, Landroid/content/ClipData$Item;->getText()Ljava/lang/CharSequence;

    .line 71
    move-result-object v4

    .line 72
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 75
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    move-result-object v3

    .line 79
    invoke-interface {p5, v3}, Landroidx/core/util/e;->accept(Ljava/lang/Object;)V

    .line 82
    :cond_4
    move-object v3, p2

    .line 83
    :goto_2
    const-string v4, ". URI: "

    .line 85
    const-string v5, "Item URI is not allowed. Item position: "

    .line 87
    if-nez p4, :cond_5

    .line 89
    invoke-virtual {v2}, Landroid/content/ClipData$Item;->getUri()Landroid/net/Uri;

    .line 92
    move-result-object v6

    .line 93
    if-eqz v6, :cond_7

    .line 95
    invoke-static {v5, v0, v4}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    move-result-object v4

    .line 99
    invoke-virtual {v2}, Landroid/content/ClipData$Item;->getUri()Landroid/net/Uri;

    .line 102
    move-result-object v2

    .line 103
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 106
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    move-result-object v2

    .line 110
    invoke-interface {p5, v2}, Landroidx/core/util/e;->accept(Ljava/lang/Object;)V

    .line 113
    goto :goto_3

    .line 114
    :cond_5
    invoke-virtual {v2}, Landroid/content/ClipData$Item;->getUri()Landroid/net/Uri;

    .line 117
    move-result-object v6

    .line 118
    if-eqz v6, :cond_8

    .line 120
    invoke-virtual {v2}, Landroid/content/ClipData$Item;->getUri()Landroid/net/Uri;

    .line 123
    move-result-object v6

    .line 124
    invoke-interface {p4, v6}, Landroidx/core/util/z;->test(Ljava/lang/Object;)Z

    .line 127
    move-result v6

    .line 128
    if-eqz v6, :cond_6

    .line 130
    goto :goto_4

    .line 131
    :cond_6
    invoke-static {v5, v0, v4}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    move-result-object v4

    .line 135
    invoke-virtual {v2}, Landroid/content/ClipData$Item;->getUri()Landroid/net/Uri;

    .line 138
    move-result-object v2

    .line 139
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 142
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 145
    move-result-object v2

    .line 146
    invoke-interface {p5, v2}, Landroidx/core/util/e;->accept(Ljava/lang/Object;)V

    .line 149
    :cond_7
    :goto_3
    move-object v2, p2

    .line 150
    goto :goto_5

    .line 151
    :cond_8
    :goto_4
    invoke-virtual {v2}, Landroid/content/ClipData$Item;->getUri()Landroid/net/Uri;

    .line 154
    move-result-object v2

    .line 155
    :goto_5
    if-nez v3, :cond_9

    .line 157
    if-eqz v2, :cond_b

    .line 159
    :cond_9
    if-nez v1, :cond_a

    .line 161
    new-instance v1, Landroid/content/ClipData;

    .line 163
    invoke-virtual {p0}, Landroid/content/ClipData;->getDescription()Landroid/content/ClipDescription;

    .line 166
    move-result-object v4

    .line 167
    new-instance v5, Landroid/content/ClipData$Item;

    .line 169
    invoke-direct {v5, v3, p2, v2}, Landroid/content/ClipData$Item;-><init>(Ljava/lang/CharSequence;Landroid/content/Intent;Landroid/net/Uri;)V

    .line 172
    invoke-direct {v1, v4, v5}, Landroid/content/ClipData;-><init>(Landroid/content/ClipDescription;Landroid/content/ClipData$Item;)V

    .line 175
    goto :goto_6

    .line 176
    :cond_a
    new-instance v4, Landroid/content/ClipData$Item;

    .line 178
    invoke-direct {v4, v3, p2, v2}, Landroid/content/ClipData$Item;-><init>(Ljava/lang/CharSequence;Landroid/content/Intent;Landroid/net/Uri;)V

    .line 181
    invoke-virtual {v1, v4}, Landroid/content/ClipData;->addItem(Landroid/content/ClipData$Item;)V

    .line 184
    :cond_b
    :goto_6
    add-int/lit8 v0, v0, 0x1

    .line 186
    goto/16 :goto_0

    .line 188
    :cond_c
    if-eqz v1, :cond_d

    .line 190
    invoke-virtual {p1, v1}, Landroid/content/Intent;->setClipData(Landroid/content/ClipData;)V

    .line 193
    :cond_d
    :goto_7
    return-void
.end method


# virtual methods
.method public u(Landroid/content/Intent;Landroidx/core/util/e;)Landroid/content/Intent;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Intent;",
            "Landroidx/core/util/e<",
            "Ljava/lang/String;",
            ">;)",
            "Landroid/content/Intent;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v1, Landroid/content/Intent;

    .line 3
    invoke-direct {v1}, Landroid/content/Intent;-><init>()V

    .line 6
    invoke-virtual {p1}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 9
    move-result-object v0

    .line 10
    iget-boolean v2, p0, Landroidx/core/content/l;->h:Z

    .line 12
    if-eqz v2, :cond_0

    .line 14
    if-eqz v0, :cond_1

    .line 16
    :cond_0
    iget-object v2, p0, Landroidx/core/content/l;->g:Landroidx/core/util/z;

    .line 18
    invoke-interface {v2, v0}, Landroidx/core/util/z;->test(Ljava/lang/Object;)Z

    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_2

    .line 24
    :cond_1
    invoke-virtual {v1, v0}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 27
    goto :goto_0

    .line 28
    :cond_2
    new-instance v2, Ljava/lang/StringBuilder;

    .line 30
    const-string v3, "Component is not allowed: "

    .line 32
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 35
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 38
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    move-result-object v0

    .line 42
    invoke-interface {p2, v0}, Landroidx/core/util/e;->accept(Ljava/lang/Object;)V

    .line 45
    new-instance v0, Landroid/content/ComponentName;

    .line 47
    const-string v2, "android"

    .line 49
    const-string v3, "java.lang.Void"

    .line 51
    invoke-direct {v0, v2, v3}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 54
    invoke-virtual {v1, v0}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 57
    :goto_0
    invoke-virtual {p1}, Landroid/content/Intent;->getPackage()Ljava/lang/String;

    .line 60
    move-result-object v0

    .line 61
    if-eqz v0, :cond_4

    .line 63
    iget-object v2, p0, Landroidx/core/content/l;->f:Landroidx/core/util/z;

    .line 65
    invoke-interface {v2, v0}, Landroidx/core/util/z;->test(Ljava/lang/Object;)Z

    .line 68
    move-result v2

    .line 69
    if-eqz v2, :cond_3

    .line 71
    goto :goto_1

    .line 72
    :cond_3
    const-string v2, "Package is not allowed: "

    .line 74
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 77
    move-result-object v0

    .line 78
    invoke-interface {p2, v0}, Landroidx/core/util/e;->accept(Ljava/lang/Object;)V

    .line 81
    goto :goto_2

    .line 82
    :cond_4
    :goto_1
    invoke-virtual {v1, v0}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 85
    :goto_2
    iget v0, p0, Landroidx/core/content/l;->a:I

    .line 87
    invoke-virtual {p1}, Landroid/content/Intent;->getFlags()I

    .line 90
    move-result v2

    .line 91
    or-int/2addr v0, v2

    .line 92
    iget v2, p0, Landroidx/core/content/l;->a:I

    .line 94
    if-ne v0, v2, :cond_5

    .line 96
    invoke-virtual {p1}, Landroid/content/Intent;->getFlags()I

    .line 99
    move-result v0

    .line 100
    invoke-virtual {v1, v0}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 103
    goto :goto_3

    .line 104
    :cond_5
    invoke-virtual {p1}, Landroid/content/Intent;->getFlags()I

    .line 107
    move-result v0

    .line 108
    and-int/2addr v0, v2

    .line 109
    invoke-virtual {v1, v0}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 112
    new-instance v0, Ljava/lang/StringBuilder;

    .line 114
    const-string v2, "The intent contains flags that are not allowed: 0x"

    .line 116
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 119
    invoke-virtual {p1}, Landroid/content/Intent;->getFlags()I

    .line 122
    move-result v2

    .line 123
    iget v3, p0, Landroidx/core/content/l;->a:I

    .line 125
    not-int v3, v3

    .line 126
    and-int/2addr v2, v3

    .line 127
    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 130
    move-result-object v2

    .line 131
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 137
    move-result-object v0

    .line 138
    invoke-interface {p2, v0}, Landroidx/core/util/e;->accept(Ljava/lang/Object;)V

    .line 141
    :goto_3
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 144
    move-result-object v0

    .line 145
    if-eqz v0, :cond_7

    .line 147
    iget-object v2, p0, Landroidx/core/content/l;->b:Landroidx/core/util/z;

    .line 149
    invoke-interface {v2, v0}, Landroidx/core/util/z;->test(Ljava/lang/Object;)Z

    .line 152
    move-result v2

    .line 153
    if-eqz v2, :cond_6

    .line 155
    goto :goto_4

    .line 156
    :cond_6
    const-string v2, "Action is not allowed: "

    .line 158
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 161
    move-result-object v0

    .line 162
    invoke-interface {p2, v0}, Landroidx/core/util/e;->accept(Ljava/lang/Object;)V

    .line 165
    goto :goto_5

    .line 166
    :cond_7
    :goto_4
    invoke-virtual {v1, v0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 169
    :goto_5
    invoke-virtual {p1}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 172
    move-result-object v0

    .line 173
    if-eqz v0, :cond_9

    .line 175
    iget-object v2, p0, Landroidx/core/content/l;->c:Landroidx/core/util/z;

    .line 177
    invoke-interface {v2, v0}, Landroidx/core/util/z;->test(Ljava/lang/Object;)Z

    .line 180
    move-result v2

    .line 181
    if-eqz v2, :cond_8

    .line 183
    goto :goto_6

    .line 184
    :cond_8
    new-instance v2, Ljava/lang/StringBuilder;

    .line 186
    const-string v3, "Data is not allowed: "

    .line 188
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 191
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 194
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 197
    move-result-object v0

    .line 198
    invoke-interface {p2, v0}, Landroidx/core/util/e;->accept(Ljava/lang/Object;)V

    .line 201
    goto :goto_7

    .line 202
    :cond_9
    :goto_6
    invoke-virtual {v1, v0}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 205
    :goto_7
    invoke-virtual {p1}, Landroid/content/Intent;->getType()Ljava/lang/String;

    .line 208
    move-result-object v0

    .line 209
    if-eqz v0, :cond_b

    .line 211
    iget-object v2, p0, Landroidx/core/content/l;->d:Landroidx/core/util/z;

    .line 213
    invoke-interface {v2, v0}, Landroidx/core/util/z;->test(Ljava/lang/Object;)Z

    .line 216
    move-result v2

    .line 217
    if-eqz v2, :cond_a

    .line 219
    goto :goto_8

    .line 220
    :cond_a
    const-string v2, "Type is not allowed: "

    .line 222
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 225
    move-result-object v0

    .line 226
    invoke-interface {p2, v0}, Landroidx/core/util/e;->accept(Ljava/lang/Object;)V

    .line 229
    goto :goto_9

    .line 230
    :cond_b
    :goto_8
    invoke-virtual {v1}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 233
    move-result-object v2

    .line 234
    invoke-virtual {v1, v2, v0}, Landroid/content/Intent;->setDataAndType(Landroid/net/Uri;Ljava/lang/String;)Landroid/content/Intent;

    .line 237
    :goto_9
    invoke-virtual {p1}, Landroid/content/Intent;->getCategories()Ljava/util/Set;

    .line 240
    move-result-object v0

    .line 241
    if-eqz v0, :cond_d

    .line 243
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 246
    move-result-object v0

    .line 247
    :goto_a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 250
    move-result v2

    .line 251
    if-eqz v2, :cond_d

    .line 253
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 256
    move-result-object v2

    .line 257
    check-cast v2, Ljava/lang/String;

    .line 259
    iget-object v3, p0, Landroidx/core/content/l;->e:Landroidx/core/util/z;

    .line 261
    invoke-interface {v3, v2}, Landroidx/core/util/z;->test(Ljava/lang/Object;)Z

    .line 264
    move-result v3

    .line 265
    if-eqz v3, :cond_c

    .line 267
    invoke-virtual {v1, v2}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    .line 270
    goto :goto_a

    .line 271
    :cond_c
    new-instance v3, Ljava/lang/StringBuilder;

    .line 273
    const-string v4, "Category is not allowed: "

    .line 275
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 278
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 281
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 284
    move-result-object v2

    .line 285
    invoke-interface {p2, v2}, Landroidx/core/util/e;->accept(Ljava/lang/Object;)V

    .line 288
    goto :goto_a

    .line 289
    :cond_d
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 292
    move-result-object v0

    .line 293
    if-eqz v0, :cond_11

    .line 295
    invoke-virtual {v0}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 298
    move-result-object v2

    .line 299
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 302
    move-result-object v2

    .line 303
    :goto_b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 306
    move-result v3

    .line 307
    if-eqz v3, :cond_11

    .line 309
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 312
    move-result-object v3

    .line 313
    check-cast v3, Ljava/lang/String;

    .line 315
    const-string v4, "android.intent.extra.STREAM"

    .line 317
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 320
    move-result v4

    .line 321
    if-eqz v4, :cond_e

    .line 323
    iget v4, p0, Landroidx/core/content/l;->a:I

    .line 325
    and-int/lit8 v4, v4, 0x1

    .line 327
    if-nez v4, :cond_e

    .line 329
    const-string v3, "Allowing Extra Stream requires also allowing at least  FLAG_GRANT_READ_URI_PERMISSION Flag."

    .line 331
    invoke-interface {p2, v3}, Landroidx/core/util/e;->accept(Ljava/lang/Object;)V

    .line 334
    goto :goto_b

    .line 335
    :cond_e
    const-string v4, "output"

    .line 337
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 340
    move-result v4

    .line 341
    if-eqz v4, :cond_f

    .line 343
    iget v4, p0, Landroidx/core/content/l;->a:I

    .line 345
    not-int v4, v4

    .line 346
    and-int/lit8 v4, v4, 0x3

    .line 348
    if-eqz v4, :cond_f

    .line 350
    const-string v3, "Allowing Extra Output requires also allowing FLAG_GRANT_READ_URI_PERMISSION and FLAG_GRANT_WRITE_URI_PERMISSION Flags."

    .line 352
    invoke-interface {p2, v3}, Landroidx/core/util/e;->accept(Ljava/lang/Object;)V

    .line 355
    goto :goto_b

    .line 356
    :cond_f
    invoke-virtual {v0, v3}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 359
    move-result-object v4

    .line 360
    iget-object v5, p0, Landroidx/core/content/l;->i:Ljava/util/Map;

    .line 362
    invoke-interface {v5, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 365
    move-result-object v5

    .line 366
    check-cast v5, Landroidx/core/util/z;

    .line 368
    if-eqz v5, :cond_10

    .line 370
    invoke-interface {v5, v4}, Landroidx/core/util/z;->test(Ljava/lang/Object;)Z

    .line 373
    move-result v5

    .line 374
    if-eqz v5, :cond_10

    .line 376
    invoke-direct {p0, v1, v3, v4}, Landroidx/core/content/l;->t(Landroid/content/Intent;Ljava/lang/String;Ljava/lang/Object;)V

    .line 379
    goto :goto_b

    .line 380
    :cond_10
    new-instance v5, Ljava/lang/StringBuilder;

    .line 382
    const-string v6, "Extra is not allowed. Key: "

    .line 384
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 387
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 390
    const-string v3, ". Value: "

    .line 392
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 395
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 398
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 401
    move-result-object v3

    .line 402
    invoke-interface {p2, v3}, Landroidx/core/util/e;->accept(Ljava/lang/Object;)V

    .line 405
    goto :goto_b

    .line 406
    :cond_11
    iget-object v2, p0, Landroidx/core/content/l;->l:Landroidx/core/util/z;

    .line 408
    iget-boolean v3, p0, Landroidx/core/content/l;->j:Z

    .line 410
    iget-object v4, p0, Landroidx/core/content/l;->k:Landroidx/core/util/z;

    .line 412
    move-object v0, p1

    .line 413
    move-object v5, p2

    .line 414
    invoke-static/range {v0 .. v5}, Landroidx/core/content/l;->x(Landroid/content/Intent;Landroid/content/Intent;Landroidx/core/util/z;ZLandroidx/core/util/z;Landroidx/core/util/e;)V

    .line 417
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 419
    const/16 p2, 0x1d

    .line 421
    if-lt p1, p2, :cond_13

    .line 423
    iget-boolean p1, p0, Landroidx/core/content/l;->m:Z

    .line 425
    if-eqz p1, :cond_12

    .line 427
    invoke-static {v0}, Landroidx/core/content/l$b;->a(Landroid/content/Intent;)Ljava/lang/String;

    .line 430
    move-result-object p1

    .line 431
    invoke-static {v1, p1}, Landroidx/core/content/l$b;->b(Landroid/content/Intent;Ljava/lang/String;)Landroid/content/Intent;

    .line 434
    goto :goto_c

    .line 435
    :cond_12
    invoke-static {v0}, Landroidx/core/content/l$b;->a(Landroid/content/Intent;)Ljava/lang/String;

    .line 438
    move-result-object p1

    .line 439
    if-eqz p1, :cond_13

    .line 441
    new-instance p1, Ljava/lang/StringBuilder;

    .line 443
    const-string p2, "Identifier is not allowed: "

    .line 445
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 448
    invoke-static {v0}, Landroidx/core/content/l$b;->a(Landroid/content/Intent;)Ljava/lang/String;

    .line 451
    move-result-object p2

    .line 452
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 455
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 458
    move-result-object p1

    .line 459
    invoke-interface {v5, p1}, Landroidx/core/util/e;->accept(Ljava/lang/Object;)V

    .line 462
    :cond_13
    :goto_c
    iget-boolean p1, p0, Landroidx/core/content/l;->n:Z

    .line 464
    if-eqz p1, :cond_14

    .line 466
    invoke-virtual {v0}, Landroid/content/Intent;->getSelector()Landroid/content/Intent;

    .line 469
    move-result-object p1

    .line 470
    invoke-virtual {v1, p1}, Landroid/content/Intent;->setSelector(Landroid/content/Intent;)V

    .line 473
    goto :goto_d

    .line 474
    :cond_14
    invoke-virtual {v0}, Landroid/content/Intent;->getSelector()Landroid/content/Intent;

    .line 477
    move-result-object p1

    .line 478
    if-eqz p1, :cond_15

    .line 480
    new-instance p1, Ljava/lang/StringBuilder;

    .line 482
    const-string p2, "Selector is not allowed: "

    .line 484
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 487
    invoke-virtual {v0}, Landroid/content/Intent;->getSelector()Landroid/content/Intent;

    .line 490
    move-result-object p2

    .line 491
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 494
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 497
    move-result-object p1

    .line 498
    invoke-interface {v5, p1}, Landroidx/core/util/e;->accept(Ljava/lang/Object;)V

    .line 501
    :cond_15
    :goto_d
    iget-boolean p1, p0, Landroidx/core/content/l;->o:Z

    .line 503
    if-eqz p1, :cond_16

    .line 505
    invoke-virtual {v0}, Landroid/content/Intent;->getSourceBounds()Landroid/graphics/Rect;

    .line 508
    move-result-object p1

    .line 509
    invoke-virtual {v1, p1}, Landroid/content/Intent;->setSourceBounds(Landroid/graphics/Rect;)V

    .line 512
    return-object v1

    .line 513
    :cond_16
    invoke-virtual {v0}, Landroid/content/Intent;->getSourceBounds()Landroid/graphics/Rect;

    .line 516
    move-result-object p1

    .line 517
    if-eqz p1, :cond_17

    .line 519
    new-instance p1, Ljava/lang/StringBuilder;

    .line 521
    const-string p2, "SourceBounds is not allowed: "

    .line 523
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 526
    invoke-virtual {v0}, Landroid/content/Intent;->getSourceBounds()Landroid/graphics/Rect;

    .line 529
    move-result-object p2

    .line 530
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 533
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 536
    move-result-object p1

    .line 537
    invoke-interface {v5, p1}, Landroidx/core/util/e;->accept(Ljava/lang/Object;)V

    .line 540
    :cond_17
    return-object v1
.end method

.method public v(Landroid/content/Intent;)Landroid/content/Intent;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/core/content/k;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-virtual {p0, p1, v0}, Landroidx/core/content/l;->u(Landroid/content/Intent;Landroidx/core/util/e;)Landroid/content/Intent;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public w(Landroid/content/Intent;)Landroid/content/Intent;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/core/content/j;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-virtual {p0, p1, v0}, Landroidx/core/content/l;->u(Landroid/content/Intent;Landroidx/core/util/e;)Landroid/content/Intent;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method
