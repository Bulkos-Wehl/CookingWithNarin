package com.cookingwithnarin.app;

import android.app.*;
import android.os.*;
import android.content.*;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.*;
import android.widget.*;
import java.util.*;

public class MainActivity extends Activity {
    private LinearLayout root;
    private boolean thai = true;
    private int servings = 2;
    private int spice = 1;
    private final int cream = Color.rgb(255,250,240);
    private final int orange = Color.rgb(234,122,38);
    private final int green = Color.rgb(42,122,82);
    private final int dark = Color.rgb(50,42,35);
    private final int paleGreen = Color.rgb(224,243,231);
    private final ArrayList<Recipe> recipes = new ArrayList<>();
    private final LinkedHashSet<String> shoppingEn = new LinkedHashSet<>();
    private final LinkedHashSet<String> shoppingTh = new LinkedHashSet<>();

    static class Recipe {
        String en, th, emoji, timeEn, timeTh, difficultyEn, difficultyTh, tipEn, tipTh;
        String[] ingredientsEn, ingredientsTh, stepsEn, stepsTh;
        Recipe(String en, String th, String emoji, String timeEn, String timeTh,
               String difficultyEn, String difficultyTh, String tipEn, String tipTh,
               String[] ingredientsEn, String[] ingredientsTh, String[] stepsEn, String[] stepsTh) {
            this.en=en; this.th=th; this.emoji=emoji; this.timeEn=timeEn; this.timeTh=timeTh;
            this.difficultyEn=difficultyEn; this.difficultyTh=difficultyTh; this.tipEn=tipEn; this.tipTh=tipTh;
            this.ingredientsEn=ingredientsEn; this.ingredientsTh=ingredientsTh; this.stepsEn=stepsEn; this.stepsTh=stepsTh;
        }
    }

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(orange);
        seedRecipes();
        showHome();
    }

    private void seedRecipes() {
        recipes.add(new Recipe("Pad Kra Pao", "ผัดกะเพรา", "🌿", "20 minutes", "20 นาที", "Easy", "ง่าย",
            "Taste before adding more fish sauce. Different brands are saltier.", "ชิมก่อนเติมน้ำปลา เพราะแต่ละยี่ห้อมีความเค็มไม่เท่ากัน",
            new String[]{"300 g minced chicken or pork", "3 cloves garlic", "2–5 chillies", "1 cup holy basil", "2 tsp oyster sauce", "2 tsp fish sauce", "1/2 tsp sugar", "Cooked jasmine rice"},
            new String[]{"ไก่หรือหมูสับ 300 กรัม", "กระเทียม 3 กลีบ", "พริก 2–5 เม็ด", "ใบกะเพรา 1 ถ้วย", "ซอสหอยนางรม 2 ช้อนชา", "น้ำปลา 2 ช้อนชา", "น้ำตาลครึ่งช้อนชา", "ข้าวสวย"},
            new String[]{"Wash the basil and prepare the ingredients.", "Crush the garlic and chillies roughly.", "Heat a little oil in a wok.", "Stir-fry garlic and chillies until fragrant.", "Add the minced meat and cook through.", "Add oyster sauce, fish sauce and sugar. Taste and adjust.", "Turn off the heat and fold in the basil.", "Serve immediately with jasmine rice."},
            new String[]{"ล้างใบกะเพราและเตรียมวัตถุดิบ", "โขลกกระเทียมกับพริกพอหยาบ", "ตั้งกระทะแล้วใส่น้ำมันเล็กน้อย", "ผัดกระเทียมกับพริกจนหอม", "ใส่เนื้อสับแล้วผัดจนสุก", "ใส่ซอสหอยนางรม น้ำปลา และน้ำตาล ชิมแล้วปรับรส", "ปิดไฟแล้วใส่ใบกะเพรา", "เสิร์ฟร้อน ๆ กับข้าวสวย"}));

        recipes.add(new Recipe("Thai Fried Rice", "ข้าวผัด", "🍚", "20 minutes", "20 นาที", "Easy", "ง่าย",
            "Cold rice gives the best texture.", "ใช้ข้าวเย็นจะผัดได้ร่วนและสวยกว่า",
            new String[]{"2 cups cold cooked rice", "2 eggs", "150 g chicken", "1 small onion", "1 tomato", "2 spring onions", "2 tsp fish sauce", "1/2 tsp sugar", "Cucumber"},
            new String[]{"ข้าวเย็น 2 ถ้วย", "ไข่ 2 ฟอง", "ไก่ 150 กรัม", "หอมใหญ่ 1 หัวเล็ก", "มะเขือเทศ 1 ลูก", "ต้นหอม 2 ต้น", "น้ำปลา 2 ช้อนชา", "น้ำตาลครึ่งช้อนชา", "แตงกวา"},
            new String[]{"Break up the cold rice so there are no lumps.", "Slice the chicken and vegetables.", "Heat oil in a wok over high heat.", "Cook the chicken until nearly done.", "Push it aside and scramble the eggs.", "Add rice and toss everything together.", "Season lightly, then taste.", "Add tomato and spring onion and toss briefly.", "Serve with cucumber."},
            new String[]{"ยีข้าวเย็นไม่ให้เป็นก้อน", "หั่นไก่และผัก", "ตั้งกระทะไฟแรงใส่น้ำมัน", "ผัดไก่จนเกือบสุก", "ดันไก่ไปด้านข้างแล้วใส่ไข่", "ใส่ข้าวแล้วผัดให้เข้ากัน", "ปรุงรสเล็กน้อยแล้วชิม", "ใส่มะเขือเทศและต้นหอม ผัดสั้น ๆ", "เสิร์ฟพร้อมแตงกวา"}));

        recipes.add(new Recipe("Tom Kha Gai", "ต้มข่าไก่", "🥥", "30 minutes", "30 นาที", "Easy", "ง่าย",
            "Add lime only after turning off the heat.", "ปิดไฟก่อนแล้วค่อยใส่น้ำมะนาว กลิ่นจะหอมกว่า",
            new String[]{"400 ml coconut milk", "300 g chicken", "2 cups stock", "5 slices galangal", "2 lemongrass stalks", "4 kaffir lime leaves", "150 g mushrooms", "2 tbsp fish sauce", "2 tbsp lime juice"},
            new String[]{"กะทิ 400 มล.", "ไก่ 300 กรัม", "น้ำซุป 2 ถ้วย", "ข่า 5 แว่น", "ตะไคร้ 2 ต้น", "ใบมะกรูด 4 ใบ", "เห็ด 150 กรัม", "น้ำปลา 2 ช้อนโต๊ะ", "น้ำมะนาว 2 ช้อนโต๊ะ"},
            new String[]{"Slice the chicken and mushrooms.", "Bruise lemongrass and tear the lime leaves.", "Simmer stock with galangal, lemongrass and lime leaves.", "Add chicken and cook until done.", "Add mushrooms and coconut milk.", "Simmer gently; do not boil hard.", "Turn off heat, then add fish sauce and lime juice.", "Taste and adjust."},
            new String[]{"หั่นไก่และเห็ด", "ทุบตะไคร้และฉีกใบมะกรูด", "ต้มน้ำซุปกับข่า ตะไคร้ และใบมะกรูด", "ใส่ไก่แล้วต้มจนสุก", "ใส่เห็ดและกะทิ", "เคี่ยวเบา ๆ อย่าให้เดือดแรง", "ปิดไฟแล้วใส่น้ำปลาและน้ำมะนาว", "ชิมและปรับรส"}));

        recipes.add(new Recipe("Green Curry Chicken", "แกงเขียวหวานไก่", "🍛", "35 minutes", "35 นาที", "Medium", "ปานกลาง",
            "Start with less curry paste and add more after tasting.", "เริ่มจากพริกแกงน้อยก่อน แล้วค่อยเพิ่มหลังชิม",
            new String[]{"400 ml coconut milk", "300 g chicken", "1–2 tbsp green curry paste", "1 cup Thai eggplant", "1/2 cup bamboo shoots", "2 tsp fish sauce", "1 tsp palm sugar", "Thai basil"},
            new String[]{"กะทิ 400 มล.", "ไก่ 300 กรัม", "พริกแกงเขียวหวาน 1–2 ช้อนโต๊ะ", "มะเขือเปราะ 1 ถ้วย", "หน่อไม้ครึ่งถ้วย", "น้ำปลา 2 ช้อนชา", "น้ำตาลปี๊บ 1 ช้อนชา", "ใบโหระพา"},
            new String[]{"Slice chicken and quarter the eggplants.", "Cook some coconut milk until fragrant.", "Fry curry paste in the coconut milk.", "Add chicken and coat it in the paste.", "Add remaining coconut milk and a little water.", "Add eggplant and bamboo shoots and simmer until tender.", "Season, taste and adjust.", "Add Thai basil and serve."},
            new String[]{"หั่นไก่และผ่ามะเขือเปราะ", "เคี่ยวกะทิบางส่วนจนหอม", "ผัดพริกแกงกับกะทิ", "ใส่ไก่แล้วผัดให้เข้ากับพริกแกง", "ใส่กะทิที่เหลือและน้ำเล็กน้อย", "ใส่มะเขือและหน่อไม้ เคี่ยวจนสุก", "ปรุงรส ชิม แล้วปรับ", "ใส่ใบโหระพาแล้วเสิร์ฟ"}));

        recipes.add(new Recipe("Thai Omelette", "ไข่เจียว", "🍳", "10 minutes", "10 นาที", "Very easy", "ง่ายมาก",
            "Classic Thai omelette needs no lime. Keep it simple.", "ไข่เจียวไทยแบบดั้งเดิมไม่ต้องใส่มะนาว ทำแบบง่าย ๆ ก็อร่อย",
            new String[]{"3 eggs", "1 tsp fish sauce", "Optional spring onion", "Oil for frying", "Jasmine rice"},
            new String[]{"ไข่ 3 ฟอง", "น้ำปลา 1 ช้อนชา", "ต้นหอมตามชอบ", "น้ำมันสำหรับทอด", "ข้าวสวย"},
            new String[]{"Crack the eggs into a bowl.", "Add fish sauce and optional spring onion.", "Beat until slightly foamy.", "Heat enough oil in a wok or pan.", "Pour in the egg mixture.", "Fry until golden, then carefully turn.", "Drain briefly and serve with rice."},
            new String[]{"ตอกไข่ใส่ชาม", "ใส่น้ำปลาและต้นหอมตามชอบ", "ตีไข่ให้ขึ้นฟองเล็กน้อย", "ตั้งน้ำมันในกระทะให้ร้อน", "เทไข่ลงกระทะ", "ทอดจนเหลืองแล้วกลับด้านอย่างระมัดระวัง", "พักให้สะเด็ดน้ำมันแล้วเสิร์ฟกับข้าว"}));

        recipes.add(new Recipe("Morning Glory Stir-Fry", "ผัดผักบุ้งไฟแดง", "🥬", "10 minutes", "10 นาที", "Easy", "ง่าย",
            "Prepare everything before heating the wok; cooking is very fast.", "เตรียมทุกอย่างให้พร้อมก่อนตั้งกระทะ เพราะเมนูนี้ผัดเร็วมาก",
            new String[]{"1 bunch morning glory", "3 cloves garlic", "2 chillies", "2 tsp oyster sauce", "1 tsp soy sauce", "1 tsp fermented soybean paste", "2 tbsp water"},
            new String[]{"ผักบุ้ง 1 กำ", "กระเทียม 3 กลีบ", "พริก 2 เม็ด", "ซอสหอยนางรม 2 ช้อนชา", "ซีอิ๊วขาว 1 ช้อนชา", "เต้าเจี้ยว 1 ช้อนชา", "น้ำ 2 ช้อนโต๊ะ"},
            new String[]{"Wash and cut the morning glory.", "Put all seasonings in one bowl.", "Heat the wok until very hot.", "Add a little oil.", "Add everything at once.", "Toss quickly until just cooked.", "Serve immediately while crisp."},
            new String[]{"ล้างและหั่นผักบุ้ง", "ใส่เครื่องปรุงทั้งหมดลงในชาม", "ตั้งกระทะให้ร้อนจัด", "ใส่น้ำมันเล็กน้อย", "เททุกอย่างลงกระทะพร้อมกัน", "ผัดเร็ว ๆ จนสุกพอดี", "เสิร์ฟทันทีเพื่อให้ผักยังกรอบ"}));

        recipes.add(new Recipe("Mango Sticky Rice", "ข้าวเหนียวมะม่วง", "🥭", "45 minutes", "45 นาที", "Easy", "ง่าย",
            "Use ripe sweet mango and serve at room temperature.", "เลือกมะม่วงสุกหวาน และเสิร์ฟที่อุณหภูมิห้อง",
            new String[]{"1 cup glutinous rice", "200 ml coconut milk", "1/3 cup sugar", "1/2 tsp salt", "2 ripe mangoes", "Toasted sesame seeds"},
            new String[]{"ข้าวเหนียว 1 ถ้วย", "กะทิ 200 มล.", "น้ำตาลหนึ่งในสามถ้วย", "เกลือครึ่งช้อนชา", "มะม่วงสุก 2 ลูก", "งาคั่ว"},
            new String[]{"Soak the sticky rice for at least 3 hours.", "Steam until tender.", "Warm coconut milk with sugar and salt; do not boil.", "Reserve a little coconut sauce.", "Mix hot rice with the remaining sauce.", "Cover and rest until absorbed.", "Peel and slice the mangoes.", "Serve together and finish with coconut sauce."},
            new String[]{"แช่ข้าวเหนียวอย่างน้อย 3 ชั่วโมง", "นึ่งข้าวเหนียวจนสุกนุ่ม", "อุ่นกะทิกับน้ำตาลและเกลือ อย่าให้เดือด", "แบ่งน้ำกะทิไว้เล็กน้อย", "ผสมข้าวเหนียวร้อนกับกะทิที่เหลือ", "ปิดฝาพักให้กะทิซึม", "ปอกและหั่นมะม่วง", "จัดเสิร์ฟและราดกะทิ"}));

        recipes.add(new Recipe("Chicken Cashew Stir-Fry", "ไก่ผัดเม็ดมะม่วง", "🥜", "25 minutes", "25 นาที", "Easy", "ง่าย",
            "Toast the cashews separately so they stay crisp.", "คั่วเม็ดมะม่วงแยกก่อน จะได้กรอบและหอม",
            new String[]{"300 g chicken breast", "1/2 cup cashews", "1 onion", "1 bell pepper", "2 spring onions", "2 tsp oyster sauce", "2 tsp soy sauce", "1/2 tsp sugar"},
            new String[]{"อกไก่ 300 กรัม", "เม็ดมะม่วงหิมพานต์ครึ่งถ้วย", "หอมใหญ่ 1 หัว", "พริกหวาน 1 ลูก", "ต้นหอม 2 ต้น", "ซอสหอยนางรม 2 ช้อนชา", "ซีอิ๊วขาว 2 ช้อนชา", "น้ำตาลครึ่งช้อนชา"},
            new String[]{"Slice the chicken and vegetables.", "Toast cashews in a dry pan and set aside.", "Stir-fry chicken until golden.", "Add onion and pepper and cook briefly.", "Add sauces and sugar.", "Taste and adjust.", "Add cashews and spring onion, toss and serve."},
            new String[]{"หั่นไก่และผัก", "คั่วเม็ดมะม่วงในกระทะแห้งแล้วพักไว้", "ผัดไก่จนเหลือง", "ใส่หอมใหญ่และพริกหวาน ผัดสั้น ๆ", "ใส่ซอสและน้ำตาล", "ชิมและปรับรส", "ใส่เม็ดมะม่วงและต้นหอม ผัดแล้วเสิร์ฟ"}));
    }

    private int dp(int n){ return (int)(n*getResources().getDisplayMetrics().density); }
    private GradientDrawable rounded(int color, int radius){ GradientDrawable g=new GradientDrawable();g.setColor(color);g.setCornerRadius(dp(radius));return g; }
    private TextView tv(String text,int size,int color,boolean bold){ TextView v=new TextView(this);v.setText(text);v.setTextSize(size);v.setTextColor(color);v.setPadding(dp(12),dp(8),dp(12),dp(8));if(bold)v.setTypeface(Typeface.DEFAULT,Typeface.BOLD);return v; }
    private Button btn(String text){ Button b=new Button(this);b.setText(text);b.setTextSize(15);b.setAllCaps(false);b.setTextColor(Color.WHITE);b.setBackground(rounded(orange,16));b.setPadding(dp(12),dp(10),dp(12),dp(10));return b; }
    private Space gap(int h){ Space s=new Space(this);s.setLayoutParams(new LinearLayout.LayoutParams(1,dp(h)));return s; }
    private void setContent(){ ScrollView s=new ScrollView(this);root=new LinearLayout(this);root.setOrientation(LinearLayout.VERTICAL);root.setPadding(dp(14),dp(14),dp(14),dp(30));root.setBackgroundColor(cream);s.addView(root);setContentView(s); }

    private TextView dishArt(Recipe r,int height){ TextView art=tv(r.emoji,76,dark,true);art.setGravity(Gravity.CENTER);art.setBackground(rounded(Color.rgb(255,238,213),24));root.addView(art,new LinearLayout.LayoutParams(-1,dp(height)));return art; }

    private void showHome(){
        setContent();
        TextView hero=tv("🍲  Cooking with Narin\nทำอาหารกับนาริน",28,Color.WHITE,true);hero.setGravity(Gravity.CENTER);hero.setBackground(rounded(orange,24));root.addView(hero,new LinearLayout.LayoutParams(-1,dp(150)));
        root.addView(tv(thai?"ทำอาหารไทยให้ง่าย ทีละขั้น":"Easy Thai cooking, one clear step at a time",18,green,true));
        LinearLayout controls=new LinearLayout(this);controls.setOrientation(LinearLayout.HORIZONTAL);
        Button lang=btn(thai?"English":"ภาษาไทย");lang.setOnClickListener(v->{thai=!thai;showHome();});controls.addView(lang,new LinearLayout.LayoutParams(0,dp(52),1));
        controls.addView(gap(8));
        Button manual=btn(thai?"คู่มือ":"Manual");manual.setOnClickListener(v->showManual());controls.addView(manual,new LinearLayout.LayoutParams(0,dp(52),1));
        controls.addView(gap(8));
        Button shop=btn((thai?"รายการซื้อ":"Shopping")+" ("+(thai?shoppingTh.size():shoppingEn.size())+")");shop.setOnClickListener(v->showShopping());controls.addView(shop,new LinearLayout.LayoutParams(0,dp(52),1));root.addView(controls);
        root.addView(tv(thai?"เลือกเมนู":"Choose a dish",23,dark,true));
        for(Recipe r:recipes){
            LinearLayout card=new LinearLayout(this);card.setOrientation(LinearLayout.HORIZONTAL);card.setGravity(Gravity.CENTER_VERTICAL);card.setPadding(dp(12),dp(10),dp(12),dp(10));card.setBackground(rounded(Color.WHITE,20));
            TextView icon=tv(r.emoji,42,dark,false);icon.setGravity(Gravity.CENTER);icon.setBackground(rounded(Color.rgb(255,242,221),16));card.addView(icon,new LinearLayout.LayoutParams(dp(78),dp(78)));
            LinearLayout words=new LinearLayout(this);words.setOrientation(LinearLayout.VERTICAL);words.addView(tv(thai?r.th:r.en,19,dark,true));words.addView(tv((thai?r.timeTh:r.timeEn)+" • "+(thai?r.difficultyTh:r.difficultyEn),14,green,false));card.addView(words,new LinearLayout.LayoutParams(0,-2,1));
            TextView arrow=tv("›",34,orange,true);card.addView(arrow);card.setOnClickListener(v->showRecipe(r));root.addView(card,new LinearLayout.LayoutParams(-1,-2));root.addView(gap(10));
        }
    }

    private void showRecipe(Recipe r){
        setContent();Button back=btn("← "+(thai?"กลับ":"Back"));back.setOnClickListener(v->showHome());root.addView(back);root.addView(gap(10));dishArt(r,190);
        root.addView(tv((thai?r.th:r.en)+"  "+r.emoji,27,dark,true));root.addView(tv((thai?r.timeTh:r.timeEn)+" • "+(thai?r.difficultyTh:r.difficultyEn),16,green,true));
        TextView tip=tv("💡 "+(thai?"เคล็ดลับของนาริน: ":"Narin's tip: ")+(thai?r.tipTh:r.tipEn),15,dark,false);tip.setBackground(rounded(paleGreen,16));root.addView(tip);root.addView(gap(8));
        root.addView(tv(thai?"จำนวนคน":"Servings",18,dark,true));LinearLayout portions=new LinearLayout(this);portions.setOrientation(LinearLayout.HORIZONTAL);for(int n:new int[]{1,2,4,6}){Button p=btn(String.valueOf(n));p.setEnabled(n!=servings);p.setOnClickListener(v->{servings=Integer.parseInt(((Button)v).getText().toString());showRecipe(r);});portions.addView(p,new LinearLayout.LayoutParams(0,dp(50),1));}root.addView(portions);
        root.addView(tv(thai?"ระดับความเผ็ด":"Spice level",18,dark,true));LinearLayout sp=new LinearLayout(this);sp.setOrientation(LinearLayout.HORIZONTAL);String[] labels=thai?new String[]{"ไม่เผ็ด","กลาง","แบบไทย"}:new String[]{"Mild","Medium","Thai hot"};for(int i=0;i<3;i++){final int x=i;Button p=btn(labels[i]);p.setEnabled(i!=spice);p.setOnClickListener(v->{spice=x;showRecipe(r);});sp.addView(p,new LinearLayout.LayoutParams(0,dp(50),1));}root.addView(sp);
        root.addView(tv(thai?"วัตถุดิบ — ติ๊กสิ่งที่มีแล้ว":"Ingredients — tick what you already have",20,dark,true));
        String[] ing=thai?r.ingredientsTh:r.ingredientsEn;ArrayList<CheckBox> checks=new ArrayList<>();for(String s:ing){CheckBox c=new CheckBox(this);c.setText(scaleText(s));c.setTextSize(16);c.setTextColor(dark);c.setPadding(dp(8),dp(6),dp(8),dp(6));checks.add(c);root.addView(c);}
        Button add=btn(thai?"เพิ่มของที่ยังไม่มีลงรายการซื้อ":"Add missing items to shopping list");add.setOnClickListener(v->{for(int i=0;i<checks.size();i++){if(!checks.get(i).isChecked()){shoppingEn.add(r.ingredientsEn[i]);shoppingTh.add(r.ingredientsTh[i]);}}Toast.makeText(this,thai?"เพิ่มลงรายการซื้อแล้ว":"Added to shopping list",Toast.LENGTH_SHORT).show();showRecipe(r);});root.addView(add);root.addView(gap(8));
        Button cook=btn(thai?"เริ่มทำอาหารทีละขั้น":"Start step-by-step cooking");cook.setOnClickListener(v->showSteps(r));root.addView(cook);
    }

    private String scaleText(String s){if(servings==2)return s;double m=servings/2.0;return s+"  ×"+(m==(int)m?String.valueOf((int)m):String.valueOf(m));}

    private void showSteps(Recipe r){setContent();Button back=btn("← "+(thai?"สูตรอาหาร":"Recipe"));back.setOnClickListener(v->showRecipe(r));root.addView(back);root.addView(tv(r.emoji+"  "+(thai?r.th:r.en),25,dark,true));boolean[] done=new boolean[(thai?r.stepsTh:r.stepsEn).length];renderStepList(r,done);}
    private void renderStepList(Recipe r,boolean[] done){while(root.getChildCount()>2)root.removeViewAt(2);String[] steps=thai?r.stepsTh:r.stepsEn;int open=0;while(open<done.length&&done[open])open++;root.addView(tv((thai?"ความคืบหน้า ":"Progress ")+open+" / "+steps.length,17,green,true));ProgressBar bar=new ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal);bar.setMax(steps.length);bar.setProgress(open);root.addView(bar,new LinearLayout.LayoutParams(-1,dp(12)));root.addView(gap(8));for(int i=0;i<steps.length;i++){final int idx=i;LinearLayout card=new LinearLayout(this);card.setOrientation(LinearLayout.VERTICAL);card.setPadding(dp(12),dp(10),dp(12),dp(10));card.setBackground(rounded(done[i]?paleGreen:(i==open?Color.WHITE:Color.rgb(239,235,228)),18));card.addView(tv((done[i]?"✓ ":(i+1)+". ")+steps[i],18,done[i]?green:dark,true));if(i==open){Button complete=btn(thai?"✓ เสร็จแล้ว — ขั้นตอนต่อไป":"✓ Done — next step");complete.setOnClickListener(v->{done[idx]=true;renderStepList(r,done);});card.addView(complete);}root.addView(card);root.addView(gap(8));}if(open==steps.length){root.addView(tv(thai?"🎉 เสร็จแล้ว! พร้อมเสิร์ฟ":"🎉 Finished! Ready to serve.",24,green,true));dishArt(r,190);Button home=btn(thai?"เลือกเมนูอื่น":"Cook another dish");home.setOnClickListener(v->showHome());root.addView(home);}}

    private void showShopping(){setContent();Button back=btn("← "+(thai?"กลับ":"Back"));back.setOnClickListener(v->showHome());root.addView(back);root.addView(tv(thai?"รายการซื้อของ":"Shopping list",28,dark,true));LinkedHashSet<String> list=thai?shoppingTh:shoppingEn;if(list.isEmpty()){root.addView(tv(thai?"ยังไม่มีของในรายการ เลือกเมนูแล้วติ๊กสิ่งที่มีอยู่":"Your list is empty. Choose a recipe and tick what you already have.",17,green,false));return;}ArrayList<String> copy=new ArrayList<>(list);for(String s:copy){CheckBox c=new CheckBox(this);c.setText(s);c.setTextSize(16);c.setOnCheckedChangeListener((b,checked)->{if(checked){int idx=copy.indexOf(s);if(idx>=0){shoppingEn.remove(new ArrayList<>(shoppingEn).get(Math.min(idx,shoppingEn.size()-1)));shoppingTh.remove(new ArrayList<>(shoppingTh).get(Math.min(idx,shoppingTh.size()-1)));}new Handler().postDelayed(this::showShopping,250);}});root.addView(c);}Button clear=btn(thai?"ล้างรายการทั้งหมด":"Clear entire list");clear.setOnClickListener(v->{shoppingEn.clear();shoppingTh.clear();showShopping();});root.addView(clear);}

    private void showManual(){setContent();Button back=btn("← "+(thai?"กลับ":"Back"));back.setOnClickListener(v->showHome());root.addView(back);root.addView(tv(thai?"คู่มือการใช้งาน":"How to use the app",28,dark,true));String[] th={"1. เลือกเมนูที่ต้องการทำ","2. เลือกจำนวนคนและระดับความเผ็ด","3. ติ๊กวัตถุดิบที่มีอยู่แล้ว","4. กดเพิ่มของที่ยังไม่มีลงรายการซื้อ","5. เปิดรายการซื้อของเมื่อต้องไปตลาด","6. กดเริ่มทำอาหาร แล้วทำตามทีละขั้น","7. กดเสร็จแล้ว ขั้นตอนนั้นจะเปลี่ยนเป็นสีเขียว"};String[] en={"1. Choose the dish you want to cook.","2. Select servings and spice level.","3. Tick the ingredients you already have.","4. Add everything missing to the shopping list.","5. Open the shopping list when you go to the market.","6. Start cooking and follow one step at a time.","7. Tap Done; completed steps turn green."};for(String s:thai?th:en){TextView row=tv(s,18,dark,false);row.setBackground(rounded(Color.WHITE,16));root.addView(row);root.addView(gap(8));}root.addView(tv(thai?"แอปนี้เป็นเวอร์ชัน 2 และสามารถเพิ่มเมนู ภาษา รูปภาพ และระบบสั่งวัตถุดิบได้ในอนาคต":"This is Version 2. More recipes, languages, images and ingredient ordering can be added later.",15,green,false));}
}
