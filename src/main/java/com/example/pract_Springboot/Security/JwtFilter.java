package com.example.pract_Springboot.Security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter {

    private final JwtService jwtserv;
    private final UserDetailsService userDservice;

    public JwtFilter(JwtService jwtService, UserDetailsService userDservice) {
        this.jwtserv = jwtService;
        this.userDservice = userDservice;
    }

    public void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain) throws IOException, ServletException {

        String h= req.getHeader("Authorization");

        if(h !=null && h.startsWith("Bearer ") && SecurityContextHolder.getContext().getAuthentication() == null) {

            try {

                String email = jwtserv.extractEmail(h.substring(7));
                UserDetails u = userDservice.loadUserByUsername(email);

                var a = new UsernamePasswordAuthenticationToken(u, null, u.getAuthorities());
                a.setDetails(new WebAuthenticationDetailsSource().buildDetails(req));
                SecurityContextHolder.getContext().setAuthentication(a);
            }
            catch (Exception ignored){

            }
        }
        chain.doFilter(req, res);


    }
}
