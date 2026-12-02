.class public final LX0/j;
.super LO0/j;
.source "SourceFile"


# instance fields
.field public final synthetic b:LX0/n;


# direct methods
.method public constructor <init>(LX0/n;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LX0/j;->b:LX0/n;

    return-void
.end method


# virtual methods
.method public final afterTextChanged(Landroid/text/Editable;)V
    .locals 0

    iget-object p1, p0, LX0/j;->b:LX0/n;

    invoke-virtual {p1}, LX0/n;->b()LX0/o;

    move-result-object p1

    invoke-virtual {p1}, LX0/o;->a()V

    return-void
.end method

.method public final beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    iget-object p1, p0, LX0/j;->b:LX0/n;

    invoke-virtual {p1}, LX0/n;->b()LX0/o;

    move-result-object p1

    invoke-virtual {p1}, LX0/o;->b()V

    return-void
.end method
