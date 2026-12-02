.class public final Lcom/jarvis/assistant/data/model/GeminiConstants;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final DEFAULT_LANGUAGE:Ljava/lang/String; = "Auto"

.field public static final DEFAULT_MODEL:Ljava/lang/String; = "models/gemini-3.1-flash-live-preview"

.field public static final DEFAULT_VOICE:Ljava/lang/String; = "Puck"

.field public static final INSTANCE:Lcom/jarvis/assistant/data/model/GeminiConstants;

.field public static final MODEL_2_0_FLASH:Ljava/lang/String; = "models/gemini-3.1-flash-live-preview"

.field public static final MODEL_2_0_FLASH_REALTIME:Ljava/lang/String; = "models/gemini-3.1-flash-live-preview"

.field public static final MODEL_3_1_FLASH:Ljava/lang/String; = "models/gemini-3.1-flash-live-preview"

.field public static final MODEL_3_1_FLASH_AGENT:Ljava/lang/String; = "models/gemini-3.1-flash-agent"

.field public static final MODEL_3_8_LIVE:Ljava/lang/String; = "models/gemini-3.8-live"

.field public static final PERSONALITY_ASSISTANT:Ljava/lang/String; = "Jarvis Pro"

.field public static final PERSONALITY_BOYFRIEND:Ljava/lang/String; = "Boyfriend Mode"

.field public static final PERSONALITY_COMPANION:Ljava/lang/String; = "Companion Mode"

.field public static final PERSONALITY_FOCUS:Ljava/lang/String; = "Focus Mode"

.field public static final PERSONALITY_GIRLFRIEND:Ljava/lang/String; = "Girlfriend Mode"

.field public static final PERSONALITY_PROFESSIONAL:Ljava/lang/String; = "Professional Mode"

.field public static final PERSONALITY_TECHGPT_X:Ljava/lang/String; = "jarvisxali Mode"

.field public static final RELEASE_API_KEY:Ljava/lang/String; = ""

.field public static final SESSION_RENEWAL_MS:J = 0x83d60L

.field private static final SUPPORTED_LANGUAGES:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final SUPPORTED_MODELS:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final SUPPORTED_PERSONALITIES:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final SUPPORTED_VOICES:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final WS_BASE_URL:Ljava/lang/String; = "wss://generativelanguage.googleapis.com/ws/google.ai.generativelanguage.v1beta.GenerativeService.BidiGenerateContent"


# direct methods
.method static constructor <clinit>()V
    .locals 16

    new-instance v0, Lcom/jarvis/assistant/data/model/GeminiConstants;

    invoke-direct {v0}, Lcom/jarvis/assistant/data/model/GeminiConstants;-><init>()V

    sput-object v0, Lcom/jarvis/assistant/data/model/GeminiConstants;->INSTANCE:Lcom/jarvis/assistant/data/model/GeminiConstants;

    const-string v0, "models/gemini-3.1-flash-agent"

    const-string v1, "models/gemini-3.1-flash-live-preview"

    const-string v2, "models/gemini-3.8-live"

    filled-new-array {v1, v2, v0}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lcom/jarvis/assistant/data/model/GeminiConstants;->SUPPORTED_MODELS:Ljava/util/List;

    const-string v12, "Bhojpuri"

    const-string v13, "Punjabi"

    const-string v1, "Auto"

    const-string v2, "English"

    const-string v3, "Hindi"

    const-string v4, "Hinglish"

    const-string v5, "Telugu"

    const-string v6, "Tamil"

    const-string v7, "Kannada"

    const-string v8, "Malayalam"

    const-string v9, "Bengali"

    const-string v10, "Marathi"

    const-string v11, "Gujarati"

    const-string v14, "Odia"

    const-string v15, "Urdu"

    filled-new-array/range {v1 .. v15}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lcom/jarvis/assistant/data/model/GeminiConstants;->SUPPORTED_LANGUAGES:Ljava/util/List;

    const-string v5, "Puck"

    const-string v6, "Leda"

    const-string v1, "Aoede"

    const-string v2, "Charon"

    const-string v3, "Kore"

    const-string v4, "Fenrir"

    const-string v7, "Orus"

    const-string v8, "Zephyr"

    filled-new-array/range {v1 .. v8}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lcom/jarvis/assistant/data/model/GeminiConstants;->SUPPORTED_VOICES:Ljava/util/List;

    const-string v4, "jarvisxali Mode"

    const-string v5, "Companion Mode"

    const-string v1, "Jarvis Pro"

    const-string v2, "Girlfriend Mode"

    const-string v3, "Boyfriend Mode"

    const-string v6, "Focus Mode"

    const-string v7, "Professional Mode"

    filled-new-array/range {v1 .. v7}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lcom/jarvis/assistant/data/model/GeminiConstants;->SUPPORTED_PERSONALITIES:Ljava/util/List;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final getSUPPORTED_LANGUAGES()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    sget-object v0, Lcom/jarvis/assistant/data/model/GeminiConstants;->SUPPORTED_LANGUAGES:Ljava/util/List;

    return-object v0
.end method

.method public final getSUPPORTED_MODELS()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    sget-object v0, Lcom/jarvis/assistant/data/model/GeminiConstants;->SUPPORTED_MODELS:Ljava/util/List;

    return-object v0
.end method

.method public final getSUPPORTED_PERSONALITIES()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    sget-object v0, Lcom/jarvis/assistant/data/model/GeminiConstants;->SUPPORTED_PERSONALITIES:Ljava/util/List;

    return-object v0
.end method

.method public final getSUPPORTED_VOICES()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    sget-object v0, Lcom/jarvis/assistant/data/model/GeminiConstants;->SUPPORTED_VOICES:Ljava/util/List;

    return-object v0
.end method
