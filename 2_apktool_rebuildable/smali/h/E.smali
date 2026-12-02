.class public Lh/E;
.super Ld0/m;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ld0/m;-><init>()V

    return-void
.end method


# virtual methods
.method public R()Landroid/app/Dialog;
    .locals 3

    new-instance v0, Lh/D;

    invoke-virtual {p0}, Ld0/t;->i()Landroid/content/Context;

    move-result-object v1

    iget v2, p0, Ld0/m;->a0:I

    invoke-direct {v0, v1, v2}, Lh/D;-><init>(Landroid/content/Context;I)V

    return-object v0
.end method

.method public final S(Landroid/app/Dialog;I)V
    .locals 3

    instance-of v0, p1, Lh/D;

    if-eqz v0, :cond_2

    move-object v0, p1

    check-cast v0, Lh/D;

    const/4 v1, 0x1

    if-eq p2, v1, :cond_1

    const/4 v2, 0x2

    if-eq p2, v2, :cond_1

    const/4 v2, 0x3

    if-eq p2, v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object p1

    const/16 p2, 0x18

    invoke-virtual {p1, p2}, Landroid/view/Window;->addFlags(I)V

    :cond_1
    invoke-virtual {v0}, Lh/D;->f()Lh/p;

    move-result-object p1

    invoke-virtual {p1, v1}, Lh/p;->g(I)Z

    goto :goto_0

    :cond_2
    invoke-super {p0, p1, p2}, Ld0/m;->S(Landroid/app/Dialog;I)V

    :goto_0
    return-void
.end method
