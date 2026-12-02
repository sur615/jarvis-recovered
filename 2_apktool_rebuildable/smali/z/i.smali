.class public final Lz/i;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:I

.field public final b:Lz/l;

.field public final c:Lz/k;

.field public final d:Lz/j;

.field public final e:Lz/m;

.field public f:Ljava/util/HashMap;


# direct methods
.method public constructor <init>()V
    .locals 9

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lz/l;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/4 v1, 0x0

    iput v1, v0, Lz/l;->a:I

    iput v1, v0, Lz/l;->b:I

    const/high16 v2, 0x3f800000    # 1.0f

    iput v2, v0, Lz/l;->c:F

    const/high16 v3, 0x7fc00000    # Float.NaN

    iput v3, v0, Lz/l;->d:F

    iput-object v0, p0, Lz/i;->b:Lz/l;

    new-instance v0, Lz/k;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/4 v4, -0x1

    iput v4, v0, Lz/k;->a:I

    iput v1, v0, Lz/k;->b:I

    iput v4, v0, Lz/k;->c:I

    iput v3, v0, Lz/k;->d:F

    iput v3, v0, Lz/k;->e:F

    iput v3, v0, Lz/k;->f:F

    iput v4, v0, Lz/k;->g:I

    const/4 v5, 0x0

    iput-object v5, v0, Lz/k;->h:Ljava/lang/String;

    iput v4, v0, Lz/k;->i:I

    iput-object v0, p0, Lz/i;->c:Lz/k;

    new-instance v0, Lz/j;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-boolean v1, v0, Lz/j;->a:Z

    iput v4, v0, Lz/j;->d:I

    iput v4, v0, Lz/j;->e:I

    const/high16 v6, -0x40800000    # -1.0f

    iput v6, v0, Lz/j;->f:F

    const/4 v7, 0x1

    iput-boolean v7, v0, Lz/j;->g:Z

    iput v4, v0, Lz/j;->h:I

    iput v4, v0, Lz/j;->i:I

    iput v4, v0, Lz/j;->j:I

    iput v4, v0, Lz/j;->k:I

    iput v4, v0, Lz/j;->l:I

    iput v4, v0, Lz/j;->m:I

    iput v4, v0, Lz/j;->n:I

    iput v4, v0, Lz/j;->o:I

    iput v4, v0, Lz/j;->p:I

    iput v4, v0, Lz/j;->q:I

    iput v4, v0, Lz/j;->r:I

    iput v4, v0, Lz/j;->s:I

    iput v4, v0, Lz/j;->t:I

    iput v4, v0, Lz/j;->u:I

    iput v4, v0, Lz/j;->v:I

    const/high16 v8, 0x3f000000    # 0.5f

    iput v8, v0, Lz/j;->w:F

    iput v8, v0, Lz/j;->x:F

    iput-object v5, v0, Lz/j;->y:Ljava/lang/String;

    iput v4, v0, Lz/j;->z:I

    iput v1, v0, Lz/j;->A:I

    const/4 v5, 0x0

    iput v5, v0, Lz/j;->B:F

    iput v4, v0, Lz/j;->C:I

    iput v4, v0, Lz/j;->D:I

    iput v4, v0, Lz/j;->E:I

    iput v1, v0, Lz/j;->F:I

    iput v1, v0, Lz/j;->G:I

    iput v1, v0, Lz/j;->H:I

    iput v1, v0, Lz/j;->I:I

    iput v1, v0, Lz/j;->J:I

    iput v1, v0, Lz/j;->K:I

    iput v1, v0, Lz/j;->L:I

    const/high16 v8, -0x80000000

    iput v8, v0, Lz/j;->M:I

    iput v8, v0, Lz/j;->N:I

    iput v8, v0, Lz/j;->O:I

    iput v8, v0, Lz/j;->P:I

    iput v8, v0, Lz/j;->Q:I

    iput v8, v0, Lz/j;->R:I

    iput v8, v0, Lz/j;->S:I

    iput v6, v0, Lz/j;->T:F

    iput v6, v0, Lz/j;->U:F

    iput v1, v0, Lz/j;->V:I

    iput v1, v0, Lz/j;->W:I

    iput v1, v0, Lz/j;->X:I

    iput v1, v0, Lz/j;->Y:I

    iput v1, v0, Lz/j;->Z:I

    iput v1, v0, Lz/j;->a0:I

    iput v1, v0, Lz/j;->b0:I

    iput v1, v0, Lz/j;->c0:I

    iput v2, v0, Lz/j;->d0:F

    iput v2, v0, Lz/j;->e0:F

    iput v4, v0, Lz/j;->f0:I

    iput v1, v0, Lz/j;->g0:I

    iput v4, v0, Lz/j;->h0:I

    iput-boolean v1, v0, Lz/j;->l0:Z

    iput-boolean v1, v0, Lz/j;->m0:Z

    iput-boolean v7, v0, Lz/j;->n0:Z

    iput v1, v0, Lz/j;->o0:I

    iput-object v0, p0, Lz/i;->d:Lz/j;

    new-instance v0, Lz/m;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput v5, v0, Lz/m;->a:F

    iput v5, v0, Lz/m;->b:F

    iput v5, v0, Lz/m;->c:F

    iput v2, v0, Lz/m;->d:F

    iput v2, v0, Lz/m;->e:F

    iput v3, v0, Lz/m;->f:F

    iput v3, v0, Lz/m;->g:F

    iput v4, v0, Lz/m;->h:I

    iput v5, v0, Lz/m;->i:F

    iput v5, v0, Lz/m;->j:F

    iput v5, v0, Lz/m;->k:F

    iput-boolean v1, v0, Lz/m;->l:Z

    iput v5, v0, Lz/m;->m:F

    iput-object v0, p0, Lz/i;->e:Lz/m;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lz/i;->f:Ljava/util/HashMap;

    return-void
.end method


# virtual methods
.method public final a(Lz/e;)V
    .locals 2

    iget-object v0, p0, Lz/i;->d:Lz/j;

    iget v1, v0, Lz/j;->h:I

    iput v1, p1, Lz/e;->e:I

    iget v1, v0, Lz/j;->i:I

    iput v1, p1, Lz/e;->f:I

    iget v1, v0, Lz/j;->j:I

    iput v1, p1, Lz/e;->g:I

    iget v1, v0, Lz/j;->k:I

    iput v1, p1, Lz/e;->h:I

    iget v1, v0, Lz/j;->l:I

    iput v1, p1, Lz/e;->i:I

    iget v1, v0, Lz/j;->m:I

    iput v1, p1, Lz/e;->j:I

    iget v1, v0, Lz/j;->n:I

    iput v1, p1, Lz/e;->k:I

    iget v1, v0, Lz/j;->o:I

    iput v1, p1, Lz/e;->l:I

    iget v1, v0, Lz/j;->p:I

    iput v1, p1, Lz/e;->m:I

    iget v1, v0, Lz/j;->q:I

    iput v1, p1, Lz/e;->n:I

    iget v1, v0, Lz/j;->r:I

    iput v1, p1, Lz/e;->o:I

    iget v1, v0, Lz/j;->s:I

    iput v1, p1, Lz/e;->s:I

    iget v1, v0, Lz/j;->t:I

    iput v1, p1, Lz/e;->t:I

    iget v1, v0, Lz/j;->u:I

    iput v1, p1, Lz/e;->u:I

    iget v1, v0, Lz/j;->v:I

    iput v1, p1, Lz/e;->v:I

    iget v1, v0, Lz/j;->F:I

    iput v1, p1, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    iget v1, v0, Lz/j;->G:I

    iput v1, p1, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    iget v1, v0, Lz/j;->H:I

    iput v1, p1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    iget v1, v0, Lz/j;->I:I

    iput v1, p1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    iget v1, v0, Lz/j;->R:I

    iput v1, p1, Lz/e;->A:I

    iget v1, v0, Lz/j;->Q:I

    iput v1, p1, Lz/e;->B:I

    iget v1, v0, Lz/j;->N:I

    iput v1, p1, Lz/e;->x:I

    iget v1, v0, Lz/j;->P:I

    iput v1, p1, Lz/e;->z:I

    iget v1, v0, Lz/j;->w:F

    iput v1, p1, Lz/e;->E:F

    iget v1, v0, Lz/j;->x:F

    iput v1, p1, Lz/e;->F:F

    iget v1, v0, Lz/j;->z:I

    iput v1, p1, Lz/e;->p:I

    iget v1, v0, Lz/j;->A:I

    iput v1, p1, Lz/e;->q:I

    iget v1, v0, Lz/j;->B:F

    iput v1, p1, Lz/e;->r:F

    iget-object v1, v0, Lz/j;->y:Ljava/lang/String;

    iput-object v1, p1, Lz/e;->G:Ljava/lang/String;

    iget v1, v0, Lz/j;->C:I

    iput v1, p1, Lz/e;->T:I

    iget v1, v0, Lz/j;->D:I

    iput v1, p1, Lz/e;->U:I

    iget v1, v0, Lz/j;->T:F

    iput v1, p1, Lz/e;->I:F

    iget v1, v0, Lz/j;->U:F

    iput v1, p1, Lz/e;->H:F

    iget v1, v0, Lz/j;->W:I

    iput v1, p1, Lz/e;->K:I

    iget v1, v0, Lz/j;->V:I

    iput v1, p1, Lz/e;->J:I

    iget-boolean v1, v0, Lz/j;->l0:Z

    iput-boolean v1, p1, Lz/e;->W:Z

    iget-boolean v1, v0, Lz/j;->m0:Z

    iput-boolean v1, p1, Lz/e;->X:Z

    iget v1, v0, Lz/j;->X:I

    iput v1, p1, Lz/e;->L:I

    iget v1, v0, Lz/j;->Y:I

    iput v1, p1, Lz/e;->M:I

    iget v1, v0, Lz/j;->Z:I

    iput v1, p1, Lz/e;->P:I

    iget v1, v0, Lz/j;->a0:I

    iput v1, p1, Lz/e;->Q:I

    iget v1, v0, Lz/j;->b0:I

    iput v1, p1, Lz/e;->N:I

    iget v1, v0, Lz/j;->c0:I

    iput v1, p1, Lz/e;->O:I

    iget v1, v0, Lz/j;->d0:F

    iput v1, p1, Lz/e;->R:F

    iget v1, v0, Lz/j;->e0:F

    iput v1, p1, Lz/e;->S:F

    iget v1, v0, Lz/j;->E:I

    iput v1, p1, Lz/e;->V:I

    iget v1, v0, Lz/j;->f:F

    iput v1, p1, Lz/e;->c:F

    iget v1, v0, Lz/j;->d:I

    iput v1, p1, Lz/e;->a:I

    iget v1, v0, Lz/j;->e:I

    iput v1, p1, Lz/e;->b:I

    iget v1, v0, Lz/j;->b:I

    iput v1, p1, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    iget v1, v0, Lz/j;->c:I

    iput v1, p1, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    iget-object v1, v0, Lz/j;->k0:Ljava/lang/String;

    if-eqz v1, :cond_0

    iput-object v1, p1, Lz/e;->Y:Ljava/lang/String;

    :cond_0
    iget v1, v0, Lz/j;->o0:I

    iput v1, p1, Lz/e;->Z:I

    iget v1, v0, Lz/j;->K:I

    invoke-virtual {p1, v1}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    iget v0, v0, Lz/j;->J:I

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginEnd(I)V

    invoke-virtual {p1}, Lz/e;->a()V

    return-void
.end method

.method public final clone()Ljava/lang/Object;
    .locals 5

    new-instance v0, Lz/i;

    invoke-direct {v0}, Lz/i;-><init>()V

    iget-object v1, v0, Lz/i;->d:Lz/j;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, p0, Lz/i;->d:Lz/j;

    iget-boolean v3, v2, Lz/j;->a:Z

    iput-boolean v3, v1, Lz/j;->a:Z

    iget v3, v2, Lz/j;->b:I

    iput v3, v1, Lz/j;->b:I

    iget v3, v2, Lz/j;->c:I

    iput v3, v1, Lz/j;->c:I

    iget v3, v2, Lz/j;->d:I

    iput v3, v1, Lz/j;->d:I

    iget v3, v2, Lz/j;->e:I

    iput v3, v1, Lz/j;->e:I

    iget v3, v2, Lz/j;->f:F

    iput v3, v1, Lz/j;->f:F

    iget-boolean v3, v2, Lz/j;->g:Z

    iput-boolean v3, v1, Lz/j;->g:Z

    iget v3, v2, Lz/j;->h:I

    iput v3, v1, Lz/j;->h:I

    iget v3, v2, Lz/j;->i:I

    iput v3, v1, Lz/j;->i:I

    iget v3, v2, Lz/j;->j:I

    iput v3, v1, Lz/j;->j:I

    iget v3, v2, Lz/j;->k:I

    iput v3, v1, Lz/j;->k:I

    iget v3, v2, Lz/j;->l:I

    iput v3, v1, Lz/j;->l:I

    iget v3, v2, Lz/j;->m:I

    iput v3, v1, Lz/j;->m:I

    iget v3, v2, Lz/j;->n:I

    iput v3, v1, Lz/j;->n:I

    iget v3, v2, Lz/j;->o:I

    iput v3, v1, Lz/j;->o:I

    iget v3, v2, Lz/j;->p:I

    iput v3, v1, Lz/j;->p:I

    iget v3, v2, Lz/j;->q:I

    iput v3, v1, Lz/j;->q:I

    iget v3, v2, Lz/j;->r:I

    iput v3, v1, Lz/j;->r:I

    iget v3, v2, Lz/j;->s:I

    iput v3, v1, Lz/j;->s:I

    iget v3, v2, Lz/j;->t:I

    iput v3, v1, Lz/j;->t:I

    iget v3, v2, Lz/j;->u:I

    iput v3, v1, Lz/j;->u:I

    iget v3, v2, Lz/j;->v:I

    iput v3, v1, Lz/j;->v:I

    iget v3, v2, Lz/j;->w:F

    iput v3, v1, Lz/j;->w:F

    iget v3, v2, Lz/j;->x:F

    iput v3, v1, Lz/j;->x:F

    iget-object v3, v2, Lz/j;->y:Ljava/lang/String;

    iput-object v3, v1, Lz/j;->y:Ljava/lang/String;

    iget v3, v2, Lz/j;->z:I

    iput v3, v1, Lz/j;->z:I

    iget v3, v2, Lz/j;->A:I

    iput v3, v1, Lz/j;->A:I

    iget v3, v2, Lz/j;->B:F

    iput v3, v1, Lz/j;->B:F

    iget v3, v2, Lz/j;->C:I

    iput v3, v1, Lz/j;->C:I

    iget v3, v2, Lz/j;->D:I

    iput v3, v1, Lz/j;->D:I

    iget v3, v2, Lz/j;->E:I

    iput v3, v1, Lz/j;->E:I

    iget v3, v2, Lz/j;->F:I

    iput v3, v1, Lz/j;->F:I

    iget v3, v2, Lz/j;->G:I

    iput v3, v1, Lz/j;->G:I

    iget v3, v2, Lz/j;->H:I

    iput v3, v1, Lz/j;->H:I

    iget v3, v2, Lz/j;->I:I

    iput v3, v1, Lz/j;->I:I

    iget v3, v2, Lz/j;->J:I

    iput v3, v1, Lz/j;->J:I

    iget v3, v2, Lz/j;->K:I

    iput v3, v1, Lz/j;->K:I

    iget v3, v2, Lz/j;->L:I

    iput v3, v1, Lz/j;->L:I

    iget v3, v2, Lz/j;->M:I

    iput v3, v1, Lz/j;->M:I

    iget v3, v2, Lz/j;->N:I

    iput v3, v1, Lz/j;->N:I

    iget v3, v2, Lz/j;->O:I

    iput v3, v1, Lz/j;->O:I

    iget v3, v2, Lz/j;->P:I

    iput v3, v1, Lz/j;->P:I

    iget v3, v2, Lz/j;->Q:I

    iput v3, v1, Lz/j;->Q:I

    iget v3, v2, Lz/j;->R:I

    iput v3, v1, Lz/j;->R:I

    iget v3, v2, Lz/j;->S:I

    iput v3, v1, Lz/j;->S:I

    iget v3, v2, Lz/j;->T:F

    iput v3, v1, Lz/j;->T:F

    iget v3, v2, Lz/j;->U:F

    iput v3, v1, Lz/j;->U:F

    iget v3, v2, Lz/j;->V:I

    iput v3, v1, Lz/j;->V:I

    iget v3, v2, Lz/j;->W:I

    iput v3, v1, Lz/j;->W:I

    iget v3, v2, Lz/j;->X:I

    iput v3, v1, Lz/j;->X:I

    iget v3, v2, Lz/j;->Y:I

    iput v3, v1, Lz/j;->Y:I

    iget v3, v2, Lz/j;->Z:I

    iput v3, v1, Lz/j;->Z:I

    iget v3, v2, Lz/j;->a0:I

    iput v3, v1, Lz/j;->a0:I

    iget v3, v2, Lz/j;->b0:I

    iput v3, v1, Lz/j;->b0:I

    iget v3, v2, Lz/j;->c0:I

    iput v3, v1, Lz/j;->c0:I

    iget v3, v2, Lz/j;->d0:F

    iput v3, v1, Lz/j;->d0:F

    iget v3, v2, Lz/j;->e0:F

    iput v3, v1, Lz/j;->e0:F

    iget v3, v2, Lz/j;->f0:I

    iput v3, v1, Lz/j;->f0:I

    iget v3, v2, Lz/j;->g0:I

    iput v3, v1, Lz/j;->g0:I

    iget v3, v2, Lz/j;->h0:I

    iput v3, v1, Lz/j;->h0:I

    iget-object v3, v2, Lz/j;->k0:Ljava/lang/String;

    iput-object v3, v1, Lz/j;->k0:Ljava/lang/String;

    iget-object v3, v2, Lz/j;->i0:[I

    if-eqz v3, :cond_0

    iget-object v4, v2, Lz/j;->j0:Ljava/lang/String;

    if-nez v4, :cond_0

    array-length v4, v3

    invoke-static {v3, v4}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v3

    iput-object v3, v1, Lz/j;->i0:[I

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    iput-object v3, v1, Lz/j;->i0:[I

    :goto_0
    iget-object v3, v2, Lz/j;->j0:Ljava/lang/String;

    iput-object v3, v1, Lz/j;->j0:Ljava/lang/String;

    iget-boolean v3, v2, Lz/j;->l0:Z

    iput-boolean v3, v1, Lz/j;->l0:Z

    iget-boolean v3, v2, Lz/j;->m0:Z

    iput-boolean v3, v1, Lz/j;->m0:Z

    iget-boolean v3, v2, Lz/j;->n0:Z

    iput-boolean v3, v1, Lz/j;->n0:Z

    iget v2, v2, Lz/j;->o0:I

    iput v2, v1, Lz/j;->o0:I

    iget-object v1, v0, Lz/i;->c:Lz/k;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, p0, Lz/i;->c:Lz/k;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v3, v2, Lz/k;->a:I

    iput v3, v1, Lz/k;->a:I

    iget v3, v2, Lz/k;->c:I

    iput v3, v1, Lz/k;->c:I

    iget v3, v2, Lz/k;->e:F

    iput v3, v1, Lz/k;->e:F

    iget v2, v2, Lz/k;->d:F

    iput v2, v1, Lz/k;->d:F

    iget-object v1, v0, Lz/i;->b:Lz/l;

    iget-object v2, p0, Lz/i;->b:Lz/l;

    iget v3, v2, Lz/l;->a:I

    iput v3, v1, Lz/l;->a:I

    iget v3, v2, Lz/l;->c:F

    iput v3, v1, Lz/l;->c:F

    iget v3, v2, Lz/l;->d:F

    iput v3, v1, Lz/l;->d:F

    iget v2, v2, Lz/l;->b:I

    iput v2, v1, Lz/l;->b:I

    iget-object v1, v0, Lz/i;->e:Lz/m;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, p0, Lz/i;->e:Lz/m;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v3, v2, Lz/m;->a:F

    iput v3, v1, Lz/m;->a:F

    iget v3, v2, Lz/m;->b:F

    iput v3, v1, Lz/m;->b:F

    iget v3, v2, Lz/m;->c:F

    iput v3, v1, Lz/m;->c:F

    iget v3, v2, Lz/m;->d:F

    iput v3, v1, Lz/m;->d:F

    iget v3, v2, Lz/m;->e:F

    iput v3, v1, Lz/m;->e:F

    iget v3, v2, Lz/m;->f:F

    iput v3, v1, Lz/m;->f:F

    iget v3, v2, Lz/m;->g:F

    iput v3, v1, Lz/m;->g:F

    iget v3, v2, Lz/m;->h:I

    iput v3, v1, Lz/m;->h:I

    iget v3, v2, Lz/m;->i:F

    iput v3, v1, Lz/m;->i:F

    iget v3, v2, Lz/m;->j:F

    iput v3, v1, Lz/m;->j:F

    iget v3, v2, Lz/m;->k:F

    iput v3, v1, Lz/m;->k:F

    iget-boolean v3, v2, Lz/m;->l:Z

    iput-boolean v3, v1, Lz/m;->l:Z

    iget v2, v2, Lz/m;->m:F

    iput v2, v1, Lz/m;->m:F

    iget v1, p0, Lz/i;->a:I

    iput v1, v0, Lz/i;->a:I

    return-object v0
.end method
