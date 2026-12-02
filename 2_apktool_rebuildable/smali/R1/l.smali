.class public final LR1/l;
.super Ll0/l0;
.source "SourceFile"


# instance fields
.field public final u:Lh1/o;

.field public final synthetic v:LR1/m;


# direct methods
.method public constructor <init>(LR1/m;Lh1/o;)V
    .locals 0

    iput-object p1, p0, LR1/l;->v:LR1/m;

    iget-object p1, p2, Lh1/o;->a:Ljava/lang/Object;

    check-cast p1, Landroid/widget/LinearLayout;

    invoke-direct {p0, p1}, Ll0/l0;-><init>(Landroid/view/View;)V

    iput-object p2, p0, LR1/l;->u:Lh1/o;

    return-void
.end method
