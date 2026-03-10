package mghira.oussama.ex2managementproduits.web;

import java.io.*;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import mghira.oussama.ex2managementproduits.dao.IProduitDao;
import mghira.oussama.ex2managementproduits.dao.IProduitDaoImp;
import mghira.oussama.ex2managementproduits.metier.entities.Produit;

@WebServlet(name = "cs", urlPatterns = {"*.do"})
public class ControlleurServlet extends HttpServlet {
    private IProduitDao metier;

    public void init() {
        metier =new IProduitDaoImp();
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String path=request.getServletPath();
        if(path.equals("/index.do")){
            request.getRequestDispatcher("produits.jsp").forward(request,response);
        }
        else if(path.equals("/chercher.do")){
            String mc=request.getParameter("motcle");
            ProduitModel produitModel=new ProduitModel();
            produitModel.setMotCle(mc);
            List<Produit> prds=metier.produitsParMc("%"+mc+"%");
            produitModel.setProduits(prds);
            request.setAttribute("produitmodel",produitModel);
            request.getRequestDispatcher("produits.jsp").forward(request,response);
        }else if(path.equals("/saisie.do")){

            request.getRequestDispatcher("saisieProduit.jsp").forward(request,response);
        } else if (path.equals("/saveProduit.do")&& request.getMethod().equals("POST")) {
            String des = request.getParameter("designation");
            double prix = Double.parseDouble(request.getParameter("prix"));
            int qte = Integer.parseInt(request.getParameter("quantity"));
            Produit p = metier.saveProduit(new Produit(des, prix, qte));
            request.setAttribute("prdsaconfirmer", p);
            request.getRequestDispatcher("confirmation.jsp").forward(request,response);
        } else if(path.equals("/supprimer.do")){
            long id=Long.parseLong(request.getParameter("id"));
            metier.deleteProduit(id);
            response.sendRedirect(request.getContextPath() + "/chercher.do?motcle=");
        }else if(path.equals("/edit.do")){
            long id=Long.parseLong(request.getParameter("id"));
            Produit p=metier.getProduit(id);
            request.setAttribute("prd",p);
            request.getRequestDispatcher("editProduit.jsp").forward(request,response);

        }else if (path.equals("/editProduit.do")&& request.getMethod().equals("POST")) {
            long id = Long.parseLong(request.getParameter("id"));
            String des = request.getParameter("designation");
            double prix = Double.parseDouble(request.getParameter("prix"));
            int qte = Integer.parseInt(request.getParameter("quantity"));
            Produit p=new Produit(des, prix, qte);
            p.setId(id);
            p = metier.updateProduit(p);
            request.setAttribute("prdsaconfirmer", p);
            request.getRequestDispatcher("confirmation.jsp").forward(request,response);
        }
        else{
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }



    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }

    public void destroy() {
    }
}