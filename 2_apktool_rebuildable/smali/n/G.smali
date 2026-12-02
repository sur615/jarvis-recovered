.class public final Ln/G;
.super Ln/u0;
.source "SourceFile"


# instance fields
.field public final synthetic k:Ln/L;

.field public final synthetic l:Ln/O;


# direct methods
.method public constructor <init>(Ln/O;Ln/O;Ln/L;)V
    .locals 0

    iput-object p1, p0, Ln/G;->l:Ln/O;

    iput-object p3, p0, Ln/G;->k:Ln/L;

    invoke-direct {p0, p2}, Ln/u0;-><init>(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public final b()Lm/C;
    .locals 1

    iget-object v0, p0, Ln/G;->k:Ln/L;

    return-object v0
.end method

.method public final c()Z
    .locals 3

    iget-object v0, p0, Ln/G;->l:Ln/O;

    invoke-virtual {v0}, Ln/O;->getInternalPopup()Ln/N;

    move-result-object v1

    invoke-interface {v1}, Ln/N;->b()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getTextDirection()I

    move-result v1

    invoke-virtual {v0}, Landroid/view/View;->getTextAlignment()I

    move-result v2

    iget-object v0, v0, Ln/O;->g:Ln/N;

    invoke-interface {v0, v1, v2}, Ln/N;->d(II)V

    :cond_0
    const/4 v0, 0x1

    return v0
.end method
