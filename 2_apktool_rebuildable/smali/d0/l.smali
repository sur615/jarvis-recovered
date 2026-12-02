.class public final Ld0/l;
.super La/a;
.source "SourceFile"


# instance fields
.field public final synthetic g:Ld0/p;

.field public final synthetic h:Ld0/m;


# direct methods
.method public constructor <init>(Ld0/m;Ld0/p;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ld0/l;->h:Ld0/m;

    iput-object p2, p0, Ld0/l;->g:Ld0/p;

    return-void
.end method


# virtual methods
.method public final H(I)Landroid/view/View;
    .locals 2

    iget-object v0, p0, Ld0/l;->g:Ld0/p;

    invoke-virtual {v0}, Ld0/p;->I()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0, p1}, Ld0/p;->H(I)Landroid/view/View;

    move-result-object p1

    return-object p1

    :cond_0
    iget-object v0, p0, Ld0/l;->h:Ld0/m;

    iget-object v0, v0, Ld0/m;->g0:Landroid/app/Dialog;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object p1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    return-object p1
.end method

.method public final I()Z
    .locals 1

    iget-object v0, p0, Ld0/l;->g:Ld0/p;

    invoke-virtual {v0}, Ld0/p;->I()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Ld0/l;->h:Ld0/m;

    iget-boolean v0, v0, Ld0/m;->k0:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0
.end method
