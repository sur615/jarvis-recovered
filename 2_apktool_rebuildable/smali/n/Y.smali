.class public final Ln/Y;
.super Ln/X;
.source "SourceFile"


# instance fields
.field public final synthetic e:Ln/Z;


# direct methods
.method public constructor <init>(Ln/Z;)V
    .locals 0

    iput-object p1, p0, Ln/Y;->e:Ln/Z;

    invoke-direct {p0, p1}, Ln/X;-><init>(Ln/Z;)V

    return-void
.end method


# virtual methods
.method public final j(IF)V
    .locals 1

    iget-object v0, p0, Ln/Y;->e:Ln/Z;

    invoke-static {v0, p1, p2}, Ln/Z;->f(Ln/Z;IF)V

    return-void
.end method
