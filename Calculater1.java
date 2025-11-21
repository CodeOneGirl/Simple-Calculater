import java.awt.*;
import java.awt.event.*;
public class Calculater1 extends Frame implements ActionListener
{
    Label  lblres, lblheader, lblnum1, lblnum2;
    TextField textnum1, textnum2;
    Button btnadd ,btnsub ,btnmul ,btnmod ,btndiv,btnreset;

    Calculater1()
    {
        setTitle("calculater ");

        lblheader=new Label("Simple Calculater",Label.CENTER);
        lblheader.setBounds(100,50,150,40);
        add(lblheader);

        lblnum1=new Label("Number 1");
        lblnum1.setBounds(50,100,70,20);
        add(lblnum1);

        textnum1=new TextField(10);
        textnum1.setBounds(120,100,150,20);
        add(textnum1);

        lblnum2=new Label("Number 2");
        lblnum2.setBounds(50,150,70,20);
        add(lblnum2);

        textnum2=new TextField(10);
        textnum2.setBounds(120,150,150,20);
        add(textnum2);

        btnadd=new Button("   +   ");
        btnadd.setBounds(120,200,40,20);
        add(btnadd);

        btnsub=new Button("   -   ");
        btnsub.setBounds(170,200,40,20);
        add(btnsub);

        btndiv=new Button("   /   ");
        btndiv.setBounds(220,200,40,20);
        add(btndiv);

        btnmul=new Button("   *   ");
        btnmul.setBounds(270,200,40,20);
        add(btnmul);

        btnmod=new Button("   %   ");
        btnmod.setBounds(320,200,40,20);
        add(btnmod);

        lblres=new Label("Result:    ",Label.CENTER);
        lblres.setBounds(100,300,250,50);
        add(lblres);

        btnreset=new Button(" C ");
        btnreset.setBounds(380,200,40,20);
        add(btnreset);

        setSize(400, 400);
        setLayout(null);
        addWindowListener(
            new WindowAdapter()
            {
                public void windowClosing(WindowEvent e) 
                {
                    dispose();
                }
            }
        );
        btnadd.addActionListener(this); 
        btnsub.addActionListener(this); 
        btnmul.addActionListener(this);
        btnmod.addActionListener(this);
        btndiv.addActionListener(this);
        btnreset.addActionListener(this);

        setVisible(true);
    }
    public void actionPerformed(ActionEvent e )
    {
        if(e.getActionCommand()== "   +   " )
        {
            float x=Float.parseFloat(textnum1.getText());
            float y=Float.parseFloat(textnum2.getText());
            float res=x + y;
            lblres.setText("Addition of "+x+"  and  "+y+" is "+res);
        }
        else if(e.getActionCommand()=="   -   ")
        {
            float x=Float.parseFloat(textnum1.getText());
            float y=Float.parseFloat(textnum2.getText());
            float res=x - y;
            lblres.setText("Subtraction of "+x+"  and  "+y+" is "+res);
        }
        else if(e.getActionCommand()=="   /   ")
        {
            float x=Float.parseFloat(textnum1.getText());
            float y=Float.parseFloat(textnum2.getText());
            float res=x / y;
            lblres.setText("Division of "+x+"  and  "+y+" is "+res);
        }
        else if(e.getActionCommand()=="   *   ")
        {
            float x=Float.parseFloat(textnum1.getText());
            float y=Float.parseFloat(textnum2.getText());
            float res=x * y;
            lblres.setText("Multiplication of "+x+"  and  "+y+" is "+res);
        }
        else if(e.getActionCommand()=="   %   ")
        {
            float x=Float.parseFloat(textnum1.getText());
            float y=Float.parseFloat(textnum2.getText());
            float res=x % y;
            lblres.setText("Modification of "+x+"  and  "+y+" is "+res);
        }
        else if(e.getActionCommand()==" C ")
        {
            lblres.setText(" ");
            textnum1.setText(" ");
            textnum2.setText(" ");
        }
    }

    public static void main(String args[])
    {
        try
        {
            new Calculater1();
        }
        catch(Exception e)
        {
            System.out.println("\n\t Exception occurred: " + e);
        }
    }
}