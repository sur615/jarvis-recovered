.class public final LP1/i;
.super Ll0/l0;
.source "SourceFile"


# instance fields
.field public final u:LL1/h;

.field public final synthetic v:LP1/j;


# direct methods
.method public constructor <init>(LP1/j;LL1/h;)V
    .locals 0

    iput-object p1, p0, LP1/i;->v:LP1/j;

    iget-object p1, p2, LL1/h;->a:Ljava/lang/Object;

    check-cast p1, Landroid/widget/LinearLayout;

    invoke-direct {p0, p1}, Ll0/l0;-><init>(Landroid/view/View;)V

    iput-object p2, p0, LP1/i;->u:LL1/h;

    return-void
.end method
