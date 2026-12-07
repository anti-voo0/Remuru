.class public Landroidx/compose/ui/platform/coreshims/c;
.super Ljava/lang/Object;
.source "ContentCaptureSessionCompat.java"

# interfaces
.implements Landroidx/compose/ui/contentcapture/o;


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/platform/coreshims/c$b;,
        Landroidx/compose/ui/platform/coreshims/c$c;,
        Landroidx/compose/ui/platform/coreshims/c$a;
    }
.end annotation


# static fields
.field private static final c:Ljava/lang/String;

.field private static final d:Ljava/lang/String;


# instance fields
.field private final a:Ljava/lang/Object;

.field private final b:Landroid/view/View;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "TREAT_AS_VIEW_TREE_APPEARING"

    sput-object v0, Landroidx/compose/ui/platform/coreshims/c;->c:Ljava/lang/String;

    const-string v0, "TREAT_AS_VIEW_TREE_APPEARED"

    sput-object v0, Landroidx/compose/ui/platform/coreshims/c;->d:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>(Landroid/view/contentcapture/ContentCaptureSession;Landroid/view/View;)V
    .locals 0
    .annotation build Landroidx/annotation/x0;
        value = 0x1d
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/platform/coreshims/c;->a:Ljava/lang/Object;

    .line 6
    iput-object p2, p0, Landroidx/compose/ui/platform/coreshims/c;->b:Landroid/view/View;

    .line 8
    return-void
.end method

.method public static i(Landroid/view/contentcapture/ContentCaptureSession;Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/c;
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x1d
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/platform/coreshims/c;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/compose/ui/platform/coreshims/c;-><init>(Landroid/view/contentcapture/ContentCaptureSession;Landroid/view/View;)V

    .line 6
    return-object v0
.end method


# virtual methods
.method public a(J)Landroid/view/autofill/AutofillId;
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1d

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/compose/ui/platform/coreshims/c;->a:Ljava/lang/Object;

    .line 9
    invoke-static {v0}, Landroidx/compose/ui/platform/coreshims/b;->a(Ljava/lang/Object;)Landroid/view/contentcapture/ContentCaptureSession;

    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Landroidx/compose/ui/platform/coreshims/c;->b:Landroid/view/View;

    .line 15
    invoke-static {v1}, Landroidx/compose/ui/platform/coreshims/d;->a(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/a;

    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Landroidx/compose/ui/platform/coreshims/a;->a()Landroid/view/autofill/AutofillId;

    .line 22
    move-result-object v1

    .line 23
    invoke-static {v0, v1, p1, p2}, Landroidx/compose/ui/platform/coreshims/c$b;->a(Landroid/view/contentcapture/ContentCaptureSession;Landroid/view/autofill/AutofillId;J)Landroid/view/autofill/AutofillId;

    .line 26
    move-result-object p1

    .line 27
    return-object p1

    .line 28
    :cond_0
    const/4 p1, 0x0

    .line 29
    return-object p1
.end method

.method public b(Landroid/view/autofill/AutofillId;Ljava/lang/CharSequence;)V
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1d

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/compose/ui/platform/coreshims/c;->a:Ljava/lang/Object;

    .line 9
    invoke-static {v0}, Landroidx/compose/ui/platform/coreshims/b;->a(Ljava/lang/Object;)Landroid/view/contentcapture/ContentCaptureSession;

    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0, p1, p2}, Landroidx/compose/ui/platform/coreshims/c$b;->f(Landroid/view/contentcapture/ContentCaptureSession;Landroid/view/autofill/AutofillId;Ljava/lang/CharSequence;)V

    .line 16
    :cond_0
    return-void
.end method

.method public c(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/view/ViewStructure;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x22

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/compose/ui/platform/coreshims/c;->a:Ljava/lang/Object;

    .line 9
    invoke-static {v0}, Landroidx/compose/ui/platform/coreshims/b;->a(Ljava/lang/Object;)Landroid/view/contentcapture/ContentCaptureSession;

    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0, p1}, Landroidx/compose/ui/platform/coreshims/c$c;->a(Landroid/view/contentcapture/ContentCaptureSession;Ljava/util/List;)V

    .line 16
    return-void

    .line 17
    :cond_0
    const/16 v1, 0x1d

    .line 19
    if-lt v0, v1, :cond_2

    .line 21
    iget-object v0, p0, Landroidx/compose/ui/platform/coreshims/c;->a:Ljava/lang/Object;

    .line 23
    invoke-static {v0}, Landroidx/compose/ui/platform/coreshims/b;->a(Ljava/lang/Object;)Landroid/view/contentcapture/ContentCaptureSession;

    .line 26
    move-result-object v0

    .line 27
    iget-object v1, p0, Landroidx/compose/ui/platform/coreshims/c;->b:Landroid/view/View;

    .line 29
    invoke-static {v0, v1}, Landroidx/compose/ui/platform/coreshims/c$b;->b(Landroid/view/contentcapture/ContentCaptureSession;Landroid/view/View;)Landroid/view/ViewStructure;

    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Landroid/view/ViewStructure;->getExtras()Landroid/os/Bundle;

    .line 36
    move-result-object v1

    .line 37
    const-string v2, "TREAT_AS_VIEW_TREE_APPEARING"

    .line 39
    const/4 v3, 0x1

    .line 40
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 43
    iget-object v1, p0, Landroidx/compose/ui/platform/coreshims/c;->a:Ljava/lang/Object;

    .line 45
    invoke-static {v1}, Landroidx/compose/ui/platform/coreshims/b;->a(Ljava/lang/Object;)Landroid/view/contentcapture/ContentCaptureSession;

    .line 48
    move-result-object v1

    .line 49
    invoke-static {v1, v0}, Landroidx/compose/ui/platform/coreshims/c$b;->d(Landroid/view/contentcapture/ContentCaptureSession;Landroid/view/ViewStructure;)V

    .line 52
    const/4 v0, 0x0

    .line 53
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 56
    move-result v1

    .line 57
    if-ge v0, v1, :cond_1

    .line 59
    iget-object v1, p0, Landroidx/compose/ui/platform/coreshims/c;->a:Ljava/lang/Object;

    .line 61
    invoke-static {v1}, Landroidx/compose/ui/platform/coreshims/b;->a(Ljava/lang/Object;)Landroid/view/contentcapture/ContentCaptureSession;

    .line 64
    move-result-object v1

    .line 65
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 68
    move-result-object v2

    .line 69
    check-cast v2, Landroid/view/ViewStructure;

    .line 71
    invoke-static {v1, v2}, Landroidx/compose/ui/platform/coreshims/c$b;->d(Landroid/view/contentcapture/ContentCaptureSession;Landroid/view/ViewStructure;)V

    .line 74
    add-int/lit8 v0, v0, 0x1

    .line 76
    goto :goto_0

    .line 77
    :cond_1
    iget-object p1, p0, Landroidx/compose/ui/platform/coreshims/c;->a:Ljava/lang/Object;

    .line 79
    invoke-static {p1}, Landroidx/compose/ui/platform/coreshims/b;->a(Ljava/lang/Object;)Landroid/view/contentcapture/ContentCaptureSession;

    .line 82
    move-result-object p1

    .line 83
    iget-object v0, p0, Landroidx/compose/ui/platform/coreshims/c;->b:Landroid/view/View;

    .line 85
    invoke-static {p1, v0}, Landroidx/compose/ui/platform/coreshims/c$b;->b(Landroid/view/contentcapture/ContentCaptureSession;Landroid/view/View;)Landroid/view/ViewStructure;

    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {p1}, Landroid/view/ViewStructure;->getExtras()Landroid/os/Bundle;

    .line 92
    move-result-object v0

    .line 93
    const-string v1, "TREAT_AS_VIEW_TREE_APPEARED"

    .line 95
    invoke-virtual {v0, v1, v3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 98
    iget-object v0, p0, Landroidx/compose/ui/platform/coreshims/c;->a:Ljava/lang/Object;

    .line 100
    invoke-static {v0}, Landroidx/compose/ui/platform/coreshims/b;->a(Ljava/lang/Object;)Landroid/view/contentcapture/ContentCaptureSession;

    .line 103
    move-result-object v0

    .line 104
    invoke-static {v0, p1}, Landroidx/compose/ui/platform/coreshims/c$b;->d(Landroid/view/contentcapture/ContentCaptureSession;Landroid/view/ViewStructure;)V

    .line 107
    :cond_2
    return-void
.end method

.method public d(Landroid/view/autofill/AutofillId;J)Landroidx/compose/ui/platform/coreshims/e;
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1d

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/compose/ui/platform/coreshims/c;->a:Ljava/lang/Object;

    .line 9
    invoke-static {v0}, Landroidx/compose/ui/platform/coreshims/b;->a(Ljava/lang/Object;)Landroid/view/contentcapture/ContentCaptureSession;

    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0, p1, p2, p3}, Landroidx/compose/ui/platform/coreshims/c$b;->c(Landroid/view/contentcapture/ContentCaptureSession;Landroid/view/autofill/AutofillId;J)Landroid/view/ViewStructure;

    .line 16
    move-result-object p1

    .line 17
    invoke-static {p1}, Landroidx/compose/ui/platform/coreshims/e;->i(Landroid/view/ViewStructure;)Landroidx/compose/ui/platform/coreshims/e;

    .line 20
    move-result-object p1

    .line 21
    return-object p1

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    return-object p1
.end method

.method public e(Landroid/view/autofill/AutofillId;)V
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1d

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/compose/ui/platform/coreshims/c;->a:Ljava/lang/Object;

    .line 9
    invoke-static {v0}, Landroidx/compose/ui/platform/coreshims/b;->a(Ljava/lang/Object;)Landroid/view/contentcapture/ContentCaptureSession;

    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0, p1}, Landroidx/compose/ui/platform/coreshims/c$b;->e(Landroid/view/contentcapture/ContentCaptureSession;Landroid/view/autofill/AutofillId;)V

    .line 16
    :cond_0
    return-void
.end method

.method public f(Landroid/view/ViewStructure;)V
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1d

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/compose/ui/platform/coreshims/c;->a:Ljava/lang/Object;

    .line 9
    invoke-static {v0}, Landroidx/compose/ui/platform/coreshims/b;->a(Ljava/lang/Object;)Landroid/view/contentcapture/ContentCaptureSession;

    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0, p1}, Landroidx/compose/ui/platform/coreshims/c$b;->d(Landroid/view/contentcapture/ContentCaptureSession;Landroid/view/ViewStructure;)V

    .line 16
    :cond_0
    return-void
.end method

.method public flush()V
    .locals 6

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1d

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/compose/ui/platform/coreshims/c;->a:Ljava/lang/Object;

    .line 9
    invoke-static {v0}, Landroidx/compose/ui/platform/coreshims/b;->a(Ljava/lang/Object;)Landroid/view/contentcapture/ContentCaptureSession;

    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Landroidx/compose/ui/platform/coreshims/c;->b:Landroid/view/View;

    .line 15
    invoke-static {v1}, Landroidx/compose/ui/platform/coreshims/d;->a(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/a;

    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Landroidx/compose/ui/platform/coreshims/a;->a()Landroid/view/autofill/AutofillId;

    .line 22
    move-result-object v1

    .line 23
    const/4 v2, 0x1

    .line 24
    new-array v2, v2, [J

    .line 26
    const-wide/high16 v3, -0x8000000000000000L

    .line 28
    const/4 v5, 0x0

    .line 29
    aput-wide v3, v2, v5

    .line 31
    invoke-static {v0, v1, v2}, Landroidx/compose/ui/platform/coreshims/c$b;->g(Landroid/view/contentcapture/ContentCaptureSession;Landroid/view/autofill/AutofillId;[J)V

    .line 34
    :cond_0
    return-void
.end method

.method public g([J)V
    .locals 4

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x22

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/compose/ui/platform/coreshims/c;->a:Ljava/lang/Object;

    .line 9
    invoke-static {v0}, Landroidx/compose/ui/platform/coreshims/b;->a(Ljava/lang/Object;)Landroid/view/contentcapture/ContentCaptureSession;

    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Landroidx/compose/ui/platform/coreshims/c;->b:Landroid/view/View;

    .line 15
    invoke-static {v1}, Landroidx/compose/ui/platform/coreshims/d;->a(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/a;

    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Landroidx/compose/ui/platform/coreshims/a;->a()Landroid/view/autofill/AutofillId;

    .line 22
    move-result-object v1

    .line 23
    invoke-static {v0, v1, p1}, Landroidx/compose/ui/platform/coreshims/c$b;->g(Landroid/view/contentcapture/ContentCaptureSession;Landroid/view/autofill/AutofillId;[J)V

    .line 26
    return-void

    .line 27
    :cond_0
    const/16 v1, 0x1d

    .line 29
    if-lt v0, v1, :cond_1

    .line 31
    iget-object v0, p0, Landroidx/compose/ui/platform/coreshims/c;->a:Ljava/lang/Object;

    .line 33
    invoke-static {v0}, Landroidx/compose/ui/platform/coreshims/b;->a(Ljava/lang/Object;)Landroid/view/contentcapture/ContentCaptureSession;

    .line 36
    move-result-object v0

    .line 37
    iget-object v1, p0, Landroidx/compose/ui/platform/coreshims/c;->b:Landroid/view/View;

    .line 39
    invoke-static {v0, v1}, Landroidx/compose/ui/platform/coreshims/c$b;->b(Landroid/view/contentcapture/ContentCaptureSession;Landroid/view/View;)Landroid/view/ViewStructure;

    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0}, Landroid/view/ViewStructure;->getExtras()Landroid/os/Bundle;

    .line 46
    move-result-object v1

    .line 47
    const-string v2, "TREAT_AS_VIEW_TREE_APPEARING"

    .line 49
    const/4 v3, 0x1

    .line 50
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 53
    iget-object v1, p0, Landroidx/compose/ui/platform/coreshims/c;->a:Ljava/lang/Object;

    .line 55
    invoke-static {v1}, Landroidx/compose/ui/platform/coreshims/b;->a(Ljava/lang/Object;)Landroid/view/contentcapture/ContentCaptureSession;

    .line 58
    move-result-object v1

    .line 59
    invoke-static {v1, v0}, Landroidx/compose/ui/platform/coreshims/c$b;->d(Landroid/view/contentcapture/ContentCaptureSession;Landroid/view/ViewStructure;)V

    .line 62
    iget-object v0, p0, Landroidx/compose/ui/platform/coreshims/c;->a:Ljava/lang/Object;

    .line 64
    invoke-static {v0}, Landroidx/compose/ui/platform/coreshims/b;->a(Ljava/lang/Object;)Landroid/view/contentcapture/ContentCaptureSession;

    .line 67
    move-result-object v0

    .line 68
    iget-object v1, p0, Landroidx/compose/ui/platform/coreshims/c;->b:Landroid/view/View;

    .line 70
    invoke-static {v1}, Landroidx/compose/ui/platform/coreshims/d;->a(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/a;

    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {v1}, Landroidx/compose/ui/platform/coreshims/a;->a()Landroid/view/autofill/AutofillId;

    .line 77
    move-result-object v1

    .line 78
    invoke-static {v0, v1, p1}, Landroidx/compose/ui/platform/coreshims/c$b;->g(Landroid/view/contentcapture/ContentCaptureSession;Landroid/view/autofill/AutofillId;[J)V

    .line 81
    iget-object p1, p0, Landroidx/compose/ui/platform/coreshims/c;->a:Ljava/lang/Object;

    .line 83
    invoke-static {p1}, Landroidx/compose/ui/platform/coreshims/b;->a(Ljava/lang/Object;)Landroid/view/contentcapture/ContentCaptureSession;

    .line 86
    move-result-object p1

    .line 87
    iget-object v0, p0, Landroidx/compose/ui/platform/coreshims/c;->b:Landroid/view/View;

    .line 89
    invoke-static {p1, v0}, Landroidx/compose/ui/platform/coreshims/c$b;->b(Landroid/view/contentcapture/ContentCaptureSession;Landroid/view/View;)Landroid/view/ViewStructure;

    .line 92
    move-result-object p1

    .line 93
    invoke-virtual {p1}, Landroid/view/ViewStructure;->getExtras()Landroid/os/Bundle;

    .line 96
    move-result-object v0

    .line 97
    const-string v1, "TREAT_AS_VIEW_TREE_APPEARED"

    .line 99
    invoke-virtual {v0, v1, v3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 102
    iget-object v0, p0, Landroidx/compose/ui/platform/coreshims/c;->a:Ljava/lang/Object;

    .line 104
    invoke-static {v0}, Landroidx/compose/ui/platform/coreshims/b;->a(Ljava/lang/Object;)Landroid/view/contentcapture/ContentCaptureSession;

    .line 107
    move-result-object v0

    .line 108
    invoke-static {v0, p1}, Landroidx/compose/ui/platform/coreshims/c$b;->d(Landroid/view/contentcapture/ContentCaptureSession;Landroid/view/ViewStructure;)V

    .line 111
    :cond_1
    return-void
.end method

.method public h()Landroid/view/contentcapture/ContentCaptureSession;
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x1d
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/coreshims/c;->a:Ljava/lang/Object;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/platform/coreshims/b;->a(Ljava/lang/Object;)Landroid/view/contentcapture/ContentCaptureSession;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
