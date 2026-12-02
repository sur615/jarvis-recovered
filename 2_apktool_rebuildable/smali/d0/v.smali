.class public final Ld0/v;
.super La/a;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/i0;
.implements Lb/A;
.implements Lm0/f;
.implements Ld0/M;


# instance fields
.field public final g:Lh/i;

.field public final h:Lh/i;

.field public final i:Landroid/os/Handler;

.field public final j:Ld0/I;

.field public final synthetic k:Lh/i;


# direct methods
.method public constructor <init>(Lh/i;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ld0/v;->k:Lh/i;

    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    new-instance v1, Ld0/I;

    invoke-direct {v1}, Ld0/I;-><init>()V

    iput-object v1, p0, Ld0/v;->j:Ld0/I;

    iput-object p1, p0, Ld0/v;->g:Lh/i;

    iput-object p1, p0, Ld0/v;->h:Lh/i;

    iput-object v0, p0, Ld0/v;->i:Landroid/os/Handler;

    return-void
.end method


# virtual methods
.method public final H(I)Landroid/view/View;
    .locals 1

    iget-object v0, p0, Ld0/v;->k:Lh/i;

    invoke-virtual {v0, p1}, Lh/i;->findViewById(I)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public final I()Z
    .locals 1

    iget-object v0, p0, Ld0/v;->k:Lh/i;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/Window;->peekDecorView()Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final a()V
    .locals 0

    return-void
.end method

.method public final b()Lm0/d;
    .locals 1

    iget-object v0, p0, Ld0/v;->k:Lh/i;

    iget-object v0, v0, Lb/o;->e:Lm0/e;

    iget-object v0, v0, Lm0/e;->b:Lm0/d;

    return-object v0
.end method

.method public final d()Landroidx/lifecycle/h0;
    .locals 1

    iget-object v0, p0, Ld0/v;->k:Lh/i;

    invoke-virtual {v0}, Lb/o;->d()Landroidx/lifecycle/h0;

    move-result-object v0

    return-object v0
.end method

.method public final e()Landroidx/lifecycle/x;
    .locals 1

    iget-object v0, p0, Ld0/v;->k:Lh/i;

    iget-object v0, v0, Lh/i;->w:Landroidx/lifecycle/x;

    return-object v0
.end method
